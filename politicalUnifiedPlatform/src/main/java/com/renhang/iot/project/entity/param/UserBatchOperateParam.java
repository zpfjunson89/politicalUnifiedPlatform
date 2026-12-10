package com.renhang.iot.project.entity.param;

import java.util.List;

/**
 * 用户批量操作参数（A1 门户管理）
 *
 * @author zhangpenghui
 * @since 2026-12-09
 */
public class UserBatchOperateParam {

    /**
     * 用户ID集合（批量操作）
     */
    private List<Long> ids;

    /**
     * 单个用户ID（关联/维护操作）
     */
    private Long userId;

    /**
     * 状态: 0-停用 1-启用 2-锁定
     */
    private String status;

    /**
     * 所属部门ID
     */
    private String deptId;

    /**
     * 关联人员ID
     */
    private Long personId;

    public List<Long> getIds() {
        return ids;
    }

    public void setIds(List<Long> ids) {
        this.ids = ids;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDeptId() {
        return deptId;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public Long getPersonId() {
        return personId;
    }

    public void setPersonId(Long personId) {
        this.personId = personId;
    }
}
