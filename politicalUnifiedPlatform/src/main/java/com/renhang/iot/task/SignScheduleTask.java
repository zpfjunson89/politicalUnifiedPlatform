package com.renhang.iot.task;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.renhang.iot.common.util.JsonEnhancer;
import com.renhang.iot.common.util.StringUtils;
import com.renhang.iot.common.util.sign.VerifyUtils;
import com.renhang.iot.framwork.hand.WebSocketHandler;
import com.renhang.iot.project.entity.iot.MWorkOrderInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SMenuInfo;
import com.renhang.iot.project.entity.system.SRoleInfo;
import com.renhang.iot.project.entity.system.SUserInfo;
import com.renhang.iot.project.entity.vo.WebsocketVo;
import com.renhang.iot.project.service.iot.MWorkOrderInfoService;
import com.renhang.iot.project.service.system.SUserInfoService;
import com.renhang.iot.project.service.system.SUserMenuInfoService;
import com.renhang.iot.project.service.system.SUserRoleInfoService;

/**
 * 验签 定时任务
 *
 * @author zhangpenghui
 * @date 18/6/25 16:32
 * @since v1.0.0
 */
@Component
//prefix：表示属性的前缀
//name：与prefix配合使用，组成完整的属性名称
//havingValue：是与配置的值对比值,当两个值相同返回true,配置类生效
@ConditionalOnProperty(prefix = "scheduling_sign", name = "enabled", havingValue = "true")
public class SignScheduleTask {

	 @Autowired
 	 private SUserInfoService userInfoService;
	 @Autowired
	 private SUserRoleInfoService userRoleInfoService;
	 @Autowired
	 private SUserMenuInfoService userMenuInfoService;
	 @Autowired
	 private VerifyUtils verifyUtils;

	 @Autowired
	 private WebSocketHandler webSocketHandler;
	 @Autowired
	 private MWorkOrderInfoService workOrderInfoService;

    /**
     * 定时任务
     * 每30秒验证签名验签
     * 执行任务
     */
    @Scheduled(cron = "*/30 * * * * ?")
    public void refreshVerifyData(){
        try {
        	 //1验证所有用户信息
        	 QueryParam tt=new QueryParam();
        	 List<SUserInfo> userList=userInfoService.getUserInfoList(tt);
        	 if(userList!=null&&userList.size()>0) {
        		 System.out.println("验证签名验签人数==="+userList.size());
        		 for(SUserInfo entity:userList){
        			 String account=entity.getAccount();
        			 String password=entity.getPassword();
        			 String authUserId=entity.getAuthUserId();
        			 String sdagta=account+"=@="+password+"=@="+authUserId;
        			 Boolean bo=verifyUtils.verifyData(sdagta, entity.getSignDataContent());
         			 if(!bo){
         				//表示验签用户基本信息不通过
         				WebsocketVo vo=new WebsocketVo("01","验签用户基本信息不通过");
         				String str=JsonEnhancer.toJson(vo);
         				webSocketHandler.sendInfo(entity.getId()+"", str);
         				/* 进行websoket推送到指定用户 */
         				continue;
         			 }
         			//2验证用户关联的角色信息
             		if(StringUtils.isNotBlank(entity.getRoleSignDataContent())){
             			QueryParam roleParam=new QueryParam();
             			roleParam.getCondition().put("userId", entity.getId());
             			List<SRoleInfo> roleList = userRoleInfoService.getUserRoleInfoList(roleParam);
             			if(roleList!=null&&roleList.size()>0) {
             				List<Integer> roleIdList = roleList.stream()
             			    .map(SRoleInfo::getId)  // 假设主键 getter 方法为 getId()
             			    .collect(Collectors.toList());
             				String jsonStr=JsonEnhancer.toJson(roleIdList);
         	                Boolean rolebo=verifyUtils.verifyData(jsonStr, entity.getRoleSignDataContent());
         	    			if(!rolebo){
         	    				//表示验证用户关联的角色菜单信息不通过
         	    				WebsocketVo vo=new WebsocketVo("01","验证用户关联的角色信息不通过");
                 				String str=JsonEnhancer.toJson(vo);
                 				webSocketHandler.sendInfo(entity.getId()+"", str);
    							/* 进行websoket推送到指定用户 */
                 				continue;
         	    			}
             			}
             		}
             		//3验证用户关联的菜单信息
             		if(StringUtils.isNotBlank(entity.getMenuSignDataContent())){
             			QueryParam menuParam=new QueryParam();
             			menuParam.getCondition().put("userId", entity.getId());
             			List<SMenuInfo> menuList = userMenuInfoService.getUserMenuInfoInfoList(menuParam);
             			if(menuList!=null&&menuList.size()>0) {
             				List<Integer> menuIdList = menuList.stream()
             			    .map(SMenuInfo::getId)  // 假设主键 getter 方法为 getId()
             			    .collect(Collectors.toList());
             				String jsonStr=JsonEnhancer.toJson(menuIdList);
         	                Boolean rolebo=verifyUtils.verifyData(jsonStr, entity.getMenuSignDataContent());
         	    			if(!rolebo){
         	    				//表示验证用户关联的角色菜单信息不通过
         	    				WebsocketVo vo=new WebsocketVo("01","验证用户关联的菜单信息不通过");
                 				String str=JsonEnhancer.toJson(vo);
                 				webSocketHandler.sendInfo(entity.getId()+"", str);
    							/* 进行websoket推送到指定用户 */
                 				continue;
         	    			}
             			}
             		}

        		 }
        	 }
        } catch (Exception e) {
        	e.printStackTrace();
        }
    }
    
    /**
     * 定时任务
     * 每1个小时对所有工单进行验签
     * 执行任务
     */
    @Scheduled(cron = "0 0 0/1 * * ?")
    public void refreshVerifyDeviceData(){
        try {
        	
          	
        	//对所有工单进行验签
          	QueryParam orderParam=new QueryParam();
          	List<MWorkOrderInfo> orderList = workOrderInfoService.getWorkOrderInfoList(orderParam);
          	if(orderList!=null&&orderList.size()>0) {
          		 for(MWorkOrderInfo entity:orderList){
        			 String orderId=entity.getId();
        			 String status=entity.getStatus();
        			 String sdagta=orderId+"=@="+status;
        			 Boolean bo=verifyUtils.verifyData(sdagta, entity.getSignDataContent());
         			 if(!bo){
         				//表示验签用户基本信息不通过
         				WebsocketVo vo=new WebsocketVo("01","工单'"+entity.getOrderName()+"'"+"验签基本信息不通过");
         				String str=JsonEnhancer.toJson(vo);
         				webSocketHandler.sendAll(str);
         				/* 进行websoket推送到指定用户 */
         				continue;
         			 }	
          		}
          }
          	 
        } catch (Exception e) {
        	e.printStackTrace();
        }
    }
    
    
    
    
    
    
    
    
    
    
    

    
 
}
