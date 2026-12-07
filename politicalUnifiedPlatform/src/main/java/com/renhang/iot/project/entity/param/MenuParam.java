package com.renhang.iot.project.entity.param;

import java.util.List;

/**
 * 菜单权限保存参数
 *
 * @author zhangpenghui
 * @date 2018/10/20 下午4:33
 * @since v1.0.0
 */
public class MenuParam {

    /**
     * 角色
     */
    private Long role;

    /**
     * 菜单
     */
    private List<Long> menus;

    public Long getRole() {
        return role;
    }

    public MenuParam setRole(Long role) {
        this.role = role;
        return this;
    }

    public List<Long> getMenus() {
        return menus;
    }

    public MenuParam setMenus(List<Long> menus) {
        this.menus = menus;
        return this;
    }
}
