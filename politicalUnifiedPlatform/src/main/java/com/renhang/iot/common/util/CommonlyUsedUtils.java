
package com.renhang.iot.common.util;


import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

import com.renhang.iot.project.entity.system.SDepartmentInfo;
import com.renhang.iot.project.entity.system.SMenuInfo;
import com.renhang.iot.project.entity.vo.ControlEchartsTimeDataStatisticVo;
import com.renhang.iot.project.entity.vo.ValueLabelVo;

/**
 * Token H获取工具类
 *
 * @author zph
 */
@Component
public class CommonlyUsedUtils {	

	public  Integer[] getSortArrayList(List<ControlEchartsTimeDataStatisticVo>list,int size,String dateType){    	
	    	if("day".equals(dateType)){
	    		size=size+1;
			}
	    	Integer[] arr=new Integer[size];
	    	for(int m=0;m<size;m++){
	    		arr[m]=0;
	    	}
	    	if(list!=null&&list.size()>0){
		    	for(int t=0;t<size;t++){
		    		int m=t;
		    		if("month".equals(dateType)||"year".equals(dateType)){
		    			m=t+1;
		    		}
		    		String dStr="";
		    		if(m<10){
		    			dStr="0"+m;
		    		}else{
		    			dStr=""+m;
		    		}
		    		for(ControlEchartsTimeDataStatisticVo ent:list){
		    			String dateStr=ent.getDateStr();
		        		if(dateStr.equals(dStr)){
	        				arr[t]=ent.getValueCount();
		    				break;
		    			}
		    		}
	    	   }
	    	}
			return arr;
	    }
	    public  Integer[] getSortWeekArrayList(List<ControlEchartsTimeDataStatisticVo>list,int size){
	    	Integer[] arr=new Integer[size];
	    	for(int m=0;m<size;m++){
	    		arr[m]=0;
	    	}
	    	if(list!=null&&list.size()>0){
		    	for(int t=0;t<size;t++){
		    		String dStr= DateUtils.getDateStrByWeekInt(t);
		    		for(ControlEchartsTimeDataStatisticVo ent:list){
		    			String dateStr=ent.getDateStr();
		        		if(dateStr.equals(dStr)){
	        				arr[t]=ent.getValueCount();
		    				break;
		    			}
		    		}
	    	   }
	    	}
			return arr;
	    }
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
