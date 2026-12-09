
package com.renhang.iot.common.util;


import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

import com.renhang.iot.project.entity.system.SDepartmentInfo;
import com.renhang.iot.project.entity.system.SMenuInfo;
import com.renhang.iot.project.entity.vo.ValueLabelVo;

/**
 * Token H获取工具类
 *
 * @author zph
 */
@Component
public class CommonlyUsedUtils {	

	 /**
     * 菜单列表转换树
     *
     * @param menus
     * @return
     */
    public List<SMenuInfo> createMenuTree(List<SMenuInfo> menus) {

        List<SMenuInfo> trees = new ArrayList<>();
        for (SMenuInfo menu : menus) {
            // 根菜单
            if (menu.getPid() == null) {
                trees.add(menu);
            }

            for (SMenuInfo it : menus) {
                if (menu.getId()==it.getPid()) {
                    if (menu.getChildren() == null) {
                        menu.setChildren(new ArrayList<>());
                    }

                    menu.getChildren().add(it);
                }
            }
        }
        return trees;
    }

    /**
     * 菜单列表转换树
     *
     * @param menus
     * @return
     */
    public  List<SDepartmentInfo> createDeptTree(List<SDepartmentInfo> deptList) {

        List<SDepartmentInfo> trees = new ArrayList<>();
        for (SDepartmentInfo dept : deptList) {
            // 根菜单
            if (dept.getParentId().equals("-1") ) {
                trees.add(dept);
            }
            String tid=dept.getId();
            for (SDepartmentInfo it : deptList) {
                if (tid.equals(it.getParentId())) {
                    if (dept.getChildren() == null) {
                    	dept.setChildren(new ArrayList<>());
                    }
                    dept.getChildren().add(it);
                }
            }
        }
        return trees;
    }
    public  List<ValueLabelVo> createValueTree(List<ValueLabelVo> rlist) {

        List<ValueLabelVo> trees = new ArrayList<>();
        for (ValueLabelVo vo : rlist) {
            // 根菜单
            if ("0".equals(vo.getPvalue()) ) {
                trees.add(vo);
            }
            String tid=vo.getValue()+"";
            for (ValueLabelVo it : rlist) {
                if (tid.equals(it.getPvalue())) {
                    if (vo.getChildren() == null) {
                    	vo.setChildren(new ArrayList<>());
                    }
                    vo.getChildren().add(it);
                }
            }
        }
        return trees;
    }
	
  
    
}
