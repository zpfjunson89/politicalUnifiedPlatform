package com.renhang.iot.common.util;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


/**
 * 常量类
 *
 * @author zhangpenghui
 * @date 18/6/20 17:13
 * @since v1.0.0
 */
@Component
public class Constants {
    /**
     * 用户信息 Session Key PC端
     */
    public static final String DEFAULT_PASSWORD = "w_123456";
    
    public static String mainPath;
    public static String configPath;
    @Value("${main.path}")
    public void setMainPath(String mainPath) {
    	Constants.mainPath = mainPath;
    	Constants.configPath=mainPath+"config/";
    }
    public static boolean taskFalg;
    @Value("${task.start}")
    public void setTaskFalg(boolean taskFalg) {
    	Constants.taskFalg = taskFalg;
    }
	
  
    
    /*
     * redis缓存
     * */

    //设备最新状态信息
    public static final String MONITOR_LAST_STATUS_MAP = "MONITOR_LAST_STATUS_MAP";
    
  
    
    //角色固定-工单审核管理人员
    public static final String ROLE_CODE_CHECK_ADMIN = "CHECK_ADMIN";
    //角色固定-工单运维人员
    public static final String ROLE_CODE_REPAIR_ADMIN = "REPAIR_ADMIN";
    

    
   //服务器文件签名数据存放redis
   public static final String SERVICE_File_SIGN_DATA_MAP = "SERVICE_File_SIGN_DATA_MAP";
    
    
    
    
    
    
    
    
}
