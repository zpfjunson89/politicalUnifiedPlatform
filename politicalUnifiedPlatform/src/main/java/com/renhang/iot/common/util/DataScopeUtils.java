package com.renhang.iot.common.util;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.renhang.iot.project.entity.system.SDepartmentInfo;
import com.renhang.iot.project.entity.system.SRoleDataScopeDept;
import com.renhang.iot.project.entity.system.SRoleInfo;
import com.renhang.iot.project.entity.system.SUserInfo;
import com.renhang.iot.project.entity.system.SUserRoleInfo;
import com.renhang.iot.project.mapper.system.SRoleDataScopeDeptMapper;
import com.renhang.iot.project.service.system.SDepartmentInfoService;
import com.renhang.iot.project.service.system.SRoleInfoService;
import com.renhang.iot.project.service.system.SUserInfoService;
import com.renhang.iot.project.service.system.SUserRoleInfoService;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 数据范围工具类（A2 角色与数据权限）
 *
 * <p>算法：当前用户 → 全部启用角色 → 合并各角色 data_scope：</p>
 * <ul>
 *     <li>1-全部：直接返回不限（unlimited=true）</li>
 *     <li>2-本部门：用户账号 department_id</li>
 *     <li>3-本部门及子部门：用户账号 department_id + 组织树递归</li>
 *     <li>4-自定义：s_role_data_scope_dept 配置的部门集合</li>
 * </ul>
 *
 * <p>业务 Service 查询约定：取 {@link #getDeptScope(Integer)}，
 * 若 {@code unlimited} 为 false 且集合非空，则往查询条件注入
 * {@code dept_id IN (deptIds)}；集合为空表示无权查看任何部门数据。</p>
 *
 * @author zhangpenghui
 * @since 2026-12-09
 */
@Component
public class DataScopeUtils {

    /**
     * 数据范围类型：全部
     */
    public static final String SCOPE_ALL = "1";
    /**
     * 数据范围类型：本部门
     */
    public static final String SCOPE_DEPT = "2";
    /**
     * 数据范围类型：本部门及子部门
     */
    public static final String SCOPE_DEPT_AND_CHILD = "3";
    /**
     * 数据范围类型：自定义
     */
    public static final String SCOPE_CUSTOM = "4";

    @Autowired
    private SUserRoleInfoService userRoleInfoService;
    @Autowired
    private SRoleInfoService roleInfoService;
    @Autowired
    private SRoleDataScopeDeptMapper roleDataScopeDeptMapper;
    @Autowired
    private SDepartmentInfoService departmentInfoService;
    @Autowired
    private SUserInfoService userInfoService;

    /**
     * 数据范围结果
     */
    public static class DeptScope {
        /**
         * 是否不限部门（全部数据）
         */
        private boolean unlimited;
        /**
         * 可访问的部门ID集合（unlimited=false 时生效）
         */
        private Set<String> deptIds = new HashSet<>();

        public DeptScope() {
        }

        public DeptScope(boolean unlimited, Set<String> deptIds) {
            this.unlimited = unlimited;
            if (deptIds != null) {
                this.deptIds = deptIds;
            }
        }

        public boolean isUnlimited() {
            return unlimited;
        }

        public void setUnlimited(boolean unlimited) {
            this.unlimited = unlimited;
        }

        public Set<String> getDeptIds() {
            return deptIds;
        }

        public void setDeptIds(Set<String> deptIds) {
            this.deptIds = deptIds;
        }
    }

    /**
     * 计算指定用户的数据范围（部门集合）
     *
     * @param userId 用户ID
     * @return 数据范围；无任何角色时返回空集合（默认不可见）
     */
    public DeptScope getDeptScope(Integer userId) {
        DeptScope result = new DeptScope(false, new HashSet<>());
        if (userId == null) {
            return result;
        }
        // 1. 用户全部启用角色
        List<SUserRoleInfo> relations = userRoleInfoService.list(
                new QueryWrapper<SUserRoleInfo>().eq("user_id", userId));
        if (relations == null || relations.isEmpty()) {
            return result;
        }
        List<Integer> roleIds = relations.stream()
                .map(SUserRoleInfo::getRoleId)
                .filter(java.util.Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());
        if (roleIds.isEmpty()) {
            return result;
        }
        List<SRoleInfo> roles = roleInfoService.listByIds(roleIds);
        if (roles == null || roles.isEmpty()) {
            return result;
        }
        roles = roles.stream()
                .filter(r -> "1".equals(r.getStatus()))
                .filter(r -> r.getIsDeleted() == null || r.getIsDeleted() == 0)
                .collect(Collectors.toList());
        if (roles.isEmpty()) {
            return result;
        }
        // 2. 合并各角色数据范围
        Set<String> customRoleIds = new HashSet<>();
        boolean needOwnDept = false;
        boolean needOwnDeptTree = false;
        for (SRoleInfo role : roles) {
            String scope = role.getDataScope();
            if (SCOPE_ALL.equals(scope)) {
                return new DeptScope(true, null);
            } else if (SCOPE_DEPT_AND_CHILD.equals(scope)) {
                needOwnDeptTree = true;
            } else if (SCOPE_DEPT.equals(scope)) {
                needOwnDept = true;
            } else if (SCOPE_CUSTOM.equals(scope)) {
                customRoleIds.add(String.valueOf(role.getId()));
            }
        }
        // 3. 本部门 / 本部门及子部门
        if (needOwnDept || needOwnDeptTree) {
            SUserInfo user = userInfoService.getById(userId);
            if (user != null && user.getDepartmentId() != null) {
                String ownDept = user.getDepartmentId();
                result.getDeptIds().add(ownDept);
                if (needOwnDeptTree) {
                    result.getDeptIds().addAll(collectSubDeptIds(ownDept));
                }
            }
        }
        // 4. 自定义部门
        if (!customRoleIds.isEmpty()) {
            List<SRoleDataScopeDept> customs = roleDataScopeDeptMapper.selectList(
                    new QueryWrapper<SRoleDataScopeDept>()
                            .in("role_id", customRoleIds.stream().map(Integer::valueOf).collect(Collectors.toList())));
            if (customs != null) {
                for (SRoleDataScopeDept item : customs) {
                    if (item.getDeptId() != null) {
                        result.getDeptIds().add(item.getDeptId());
                    }
                }
            }
        }
        return result;
    }

    /**
     * 收集组织及其全部子组织ID（广度优先）
     *
     * @param rootId 根组织ID
     * @return 组织ID集合（含根）
     */
    public List<String> collectSubDeptIds(String rootId) {
        List<String> result = new ArrayList<>();
        if (rootId == null || rootId.isEmpty()) {
            return result;
        }
        result.add(rootId);
        List<SDepartmentInfo> all = departmentInfoService.list();
        if (all == null || all.isEmpty()) {
            return result;
        }
        LinkedList<String> queue = new LinkedList<>();
        queue.add(rootId);
        while (!queue.isEmpty()) {
            String current = queue.poll();
            for (SDepartmentInfo dept : all) {
                if (current.equals(dept.getParentId())) {
                    String childId = dept.getId();
                    if (!result.contains(childId)) {
                        result.add(childId);
                        queue.add(childId);
                    }
                }
            }
        }
        return result;
    }
}
