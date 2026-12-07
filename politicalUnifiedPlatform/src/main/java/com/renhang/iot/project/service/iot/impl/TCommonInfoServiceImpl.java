package com.renhang.iot.project.service.iot.impl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.renhang.iot.common.util.StringUtils;
import com.renhang.iot.project.entity.enums.UserExcludedType;
import com.renhang.iot.project.entity.param.SystemFileInfo;
import com.renhang.iot.project.entity.system.SPermissionInfo;
import com.renhang.iot.project.entity.system.SRoleMenuInfo;
import com.renhang.iot.project.entity.system.SRolePermissionInfo;
import com.renhang.iot.project.entity.system.SUserExcludeInfo;
import com.renhang.iot.project.entity.system.SUserInfo;
import com.renhang.iot.project.entity.system.SUserMenuInfo;
import com.renhang.iot.project.entity.system.SUserPermissionInfo;
import com.renhang.iot.project.entity.system.SUserRoleInfo;
import com.renhang.iot.project.mapper.system.SPermissionInfoMapper;
import com.renhang.iot.project.mapper.system.SRoleMenuInfoMapper;
import com.renhang.iot.project.mapper.system.SRolePermissionInfoMapper;
import com.renhang.iot.project.mapper.system.SUserExcludeInfoMapper;
import com.renhang.iot.project.mapper.system.SUserInfoMapper;
import com.renhang.iot.project.mapper.system.SUserMenuInfoMapper;
import com.renhang.iot.project.mapper.system.SUserPermissionInfoMapper;
import com.renhang.iot.project.mapper.system.SUserRoleInfoMapper;
import com.renhang.iot.project.service.iot.TCommonInfoService;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 公共类型 服务类
 * </p>
 *
 * @author zph123
 * @since 2022-06-09
 */
@Service
public class TCommonInfoServiceImpl  implements TCommonInfoService {
	//D:/dataSource/data/publicSentiment
	 @Value("${main.path}")
     private String baseDir;
	 
	 @Autowired
	 private SRolePermissionInfoMapper  rolePermissionInfoMapper ;
	 @Autowired
	 private SRoleMenuInfoMapper roleMenuInfoMapper;
	 @Autowired
	 private SUserMenuInfoMapper userMenuInfoMapper;
	 @Autowired
	 private SUserPermissionInfoMapper userPermissionInfoMapper;
	 @Autowired
	 private SUserRoleInfoMapper userRoleInfoMapper;
	 @Autowired
	 private SUserExcludeInfoMapper userExcludeInfoMapper;
	 @Autowired
	 private SPermissionInfoMapper permissionInfoMapper;
	 @Autowired
	 private SUserInfoMapper userInfoMapper;
	/* 
	 * 获取指定路径下的文件列表 
	 * */
	@Override
	@Transactional(readOnly = true)
    public List<SystemFileInfo> listFiles(String path) {
        List<SystemFileInfo> fileList = new ArrayList<>();
        String newPath=baseDir;
        if(StringUtils.isNotBlank(path)) {
        	newPath=baseDir + File.separator + path;
        }
        System.out.println("newPath=="+newPath);
        File directory = new File(newPath);

        if (directory.exists() && directory.isDirectory()) {
            for (File file : directory.listFiles()) {
            	SystemFileInfo fileInfo = new SystemFileInfo();
                fileInfo.setName(file.getName());
                String absPath=file.getAbsolutePath().replace("\\", "/");
                String pathd=absPath.replace(baseDir, "");
                fileInfo.setPath(pathd);
                fileInfo.setDirectory(file.isDirectory()+"");
                fileInfo.setSize(file.isFile() ? file.length() : 0);
                fileList.add(fileInfo);
            }
        }
        return fileList;
    }
	/**
     * 获取用户最终操作权限列表
     * 用户权限 = (用户个人操作权限 + 用户角色操作权限) - 排除权限操作列表
     * @param userId 用户ID
     * @return 权限id集合
     */
	 @Override
	 @Transactional(readOnly = true)
	 public Set<Integer> getUserFinalOperPermissions(Integer userId) {
	        Set<Integer> allPermissions = new HashSet<Integer>();
	        
	        // 1. 获取用户个人权限
	        Set<Integer> personalPermissions = getUserPersonalPermissions(userId);
	        allPermissions.addAll(personalPermissions);
	        
	        // 2. 获取用户角色权限（通过用户关联的角色获取权限）
	        Set<Integer> rolePermissions = getUserRolePermissions(userId);
	        allPermissions.addAll(rolePermissions);
	        
	        // 3. 获取排除权限列表
	        Set<Integer> excludedPermissions = getExcluded(userId,UserExcludedType.type_01.getKey());
	        
	        // 4. 最终权限 = 所有权限 - 排除权限
	        allPermissions.removeAll(excludedPermissions);

	        return allPermissions;
	 }
	
	//获取用户个人操作权限（权限id）
    private Set<Integer> getUserPersonalPermissions(Integer userId) {
	        LambdaQueryWrapper<SUserPermissionInfo> wrapper = new LambdaQueryWrapper<>();
	        wrapper.eq(SUserPermissionInfo::getUserId, userId);
	        List<SUserPermissionInfo> userPerms = userPermissionInfoMapper.selectList(wrapper);
	        if (userPerms.isEmpty()) return new HashSet<>();
	        //转Set<Integer>
	        return userPerms.stream()
	                .map(SUserPermissionInfo::getPermId)
	                .collect(Collectors.toSet());
	}
	 //获取用户角色操作权限（通过用户关联的角色）
	private Set<Integer> getUserRolePermissions(Integer userId) {
	        // 获取用户关联的角色
	        LambdaQueryWrapper<SUserRoleInfo> roleWrapper = new LambdaQueryWrapper<>();
	        roleWrapper.eq(SUserRoleInfo::getUserId, userId);
	        List<SUserRoleInfo> userRoles = userRoleInfoMapper.selectList(roleWrapper);
	        
	        if (userRoles.isEmpty()) return new HashSet<>();
	        
	        List<Integer> roleIds = userRoles.stream()
	                .map(SUserRoleInfo::getRoleId)
	                .collect(Collectors.toList());
	        
	        // 获取角色关联的权限
	        LambdaQueryWrapper<SRolePermissionInfo> permWrapper = new LambdaQueryWrapper<>();
	        permWrapper.in(SRolePermissionInfo::getRoleId, roleIds);
	        List<SRolePermissionInfo> rolePerms = rolePermissionInfoMapper.selectList(permWrapper);
	        
	        if (rolePerms.isEmpty()) return new HashSet<>();
	        
	        return  rolePerms.stream()
	                .map(SRolePermissionInfo::getPermId)
	                .collect(Collectors.toSet());
	 }
	
	//获取用户被排除的权限操作
    private Set<Integer> getExcluded(Integer userId,String type) {
        LambdaQueryWrapper<SUserExcludeInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SUserExcludeInfo::getUserId, userId)
               .eq(SUserExcludeInfo::getExcludeType, type);
        List<SUserExcludeInfo> excludes = userExcludeInfoMapper.selectList(wrapper);
        
        if (excludes.isEmpty()) return new HashSet<>();
        
        return  excludes.stream()
                .map(SUserExcludeInfo::getExcludeId)
                .collect(Collectors.toSet());
    }
	
    @Override
    public Set<Integer> getUserFinalAllMenuList(Integer userId) {
        Set<Integer> allMenus = new HashSet<>();
        
        // 1. 获取用户个人菜单
        Set<Integer> personalMenus = getUserPersonalMenus(userId);
        allMenus.addAll(personalMenus);
        
        // 2. 获取用户角色菜单
        Set<Integer> roleMenus = getUserRoleMenus(userId);
        allMenus.addAll(roleMenus);
        
        // 3. 获取排除菜单列表
        Set<Integer> excludedMenus = getExcluded(userId,UserExcludedType.type_00.getKey());
        
        // 4. 最终菜单 = 所有菜单 - 排除菜单
        allMenus.removeAll(excludedMenus);
        
        
        return allMenus;
    }
    /**
     * 获取用户个人菜单
     */
    private Set<Integer> getUserPersonalMenus(Integer userId) {
        LambdaQueryWrapper<SUserMenuInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SUserMenuInfo::getUserId, userId);
        List<SUserMenuInfo> userMenus = userMenuInfoMapper.selectList(wrapper);
        return userMenus.stream()
                .map(SUserMenuInfo::getMenuId)
                .collect(Collectors.toSet());
    }
    //获取用户角色菜单
    private Set<Integer> getUserRoleMenus(Integer userId) {
        // 获取用户关联的角色
        LambdaQueryWrapper<SUserRoleInfo> roleWrapper = new LambdaQueryWrapper<>();
        roleWrapper.eq(SUserRoleInfo::getUserId, userId);
        List<SUserRoleInfo> userRoles = userRoleInfoMapper.selectList(roleWrapper);
        
        if (userRoles.isEmpty()) return new HashSet<>();
        
        List<Integer> roleIds = userRoles.stream()
                .map(SUserRoleInfo::getRoleId)
                .collect(Collectors.toList());
        
        // 获取角色关联的菜单
        LambdaQueryWrapper<SRoleMenuInfo> menuWrapper = new LambdaQueryWrapper<>();
        menuWrapper.in(SRoleMenuInfo::getRoleId, roleIds);
        List<SRoleMenuInfo> roleMenus = roleMenuInfoMapper.selectList(menuWrapper);
        
        return roleMenus.stream()
                .map(SRoleMenuInfo::getMenuId)
                .collect(Collectors.toSet());
    }
    /**
     * 检查用户是否有某个操作权限
     * @param userId 用户ID
     * @param permCode 权限码
     * @return 是否有操作权限
     */
	@Override
	public boolean hasOperPermission(Integer userId, String permCode) {
		if (userId == null || permCode == null) return false;
        Set<Integer> permIds = getUserFinalOperPermissions(userId);
        Set<String> permCodes=getPermissionCodesByIds(permIds);
        return permCodes.contains(permCode);
	}
	/**
     * 检查用户是否有某个菜单权限
     * @param userId 用户ID
     * @param menuId 菜单ID
     * @return 是否有权限
     */
	@Override
	public boolean hasMenuPermission(Integer userId, Integer menuId) {
		 if (userId == null || menuId == null) return false;
	     Set<Integer> menus = getUserFinalAllMenuList(userId);
	     return menus.contains(menuId);
	}
	/**
     * 根据权限ID列表获取权限码
     */
    private Set<String> getPermissionCodesByIds(Set<Integer> permIds) {
        if (permIds == null || permIds.isEmpty()) return new HashSet<>();
        LambdaQueryWrapper<SPermissionInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(SPermissionInfo::getId, permIds);
        List<SPermissionInfo> permissions = permissionInfoMapper.selectList(wrapper);
        return permissions.stream()
                .map(SPermissionInfo::getCode)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
    }
    /**
     * 检查用户是否有某个角色
     * @param userId 用户ID
     * @param roleCode 角色code
     * @return 是否有角色
     */
    @Override
	public boolean hasRolePermission(String userId, String roleCode) {
    	if (StringUtils.isnull(userId) || StringUtils.isBlank(roleCode)) {
            return false;
        }
    	// 工单审核管理员
    	List<SUserInfo> list=userInfoMapper.getUserInfoListByCode(roleCode);
    	if (list==null||list.size()==0) {
            return false;
        }
    	return list.stream()
    	            .map(SUserInfo::getId)
    	            .map(String::valueOf)
    	            .anyMatch(id -> id.equals(userId));
    }
    
    
    
    
    
}
