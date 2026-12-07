package com.renhang.iot.project.service.iot;

import java.util.List;
import java.util.Set;

import com.renhang.iot.project.entity.param.SystemFileInfo;


/**
 * <p>
 * 公共类型 服务类
 * </p>
 *
 * @author zph123
 * @since 2022-06-09
 */
public interface TCommonInfoService {
	/* 
	 * 获取指定路径下的文件列表 
	 * */
	List<SystemFileInfo> listFiles(String path);
	/**
     * 获取用户最终菜单列表
     * 用户菜单 = (用户个人菜单 + 用户角色菜单) - 排除菜单列表
     * @param userId 用户ID
     * @return 菜单ID集合
     */
    Set<Integer> getUserFinalAllMenuList(Integer userId);

    /**
     * 获取用户最终操作权限列表
     * 用户权限 = (用户个人操作权限 + 用户角色操作权限) - 排除操作权限列表
     * @param userId 用户ID
     * @return 权限id集合
     */
    Set<Integer> getUserFinalOperPermissions(Integer userId);
    /**
     * 检查用户是否有某个操作权限
     * @param userId 用户ID
     * @param permCode 权限码
     * @return 是否有操作权限
     */
    boolean hasOperPermission(Integer userId, String permCode);
    
    /**
     * 检查用户是否有某个菜单权限
     * @param userId 用户ID
     * @param menuId 菜单ID
     * @return 是否有菜单权限
     */
    boolean hasMenuPermission(Integer userId, Integer menuId);
    /**
     * 检查用户是否有某个角色
     * @param userId 用户ID
     * @param roleCode 角色code
     * @return 是否有角色
     */
    boolean hasRolePermission(String userId, String roleCode);
}
