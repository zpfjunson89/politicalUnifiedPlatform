package com.renhang.iot.project.web.system;

import com.alibaba.fastjson.JSONObject;
import com.renhang.iot.common.util.Constants;
import com.renhang.iot.common.util.DateUtils;
import com.renhang.iot.common.util.ExtUtils;
import com.renhang.iot.common.util.JsonEnhancer;
import com.renhang.iot.framwork.annotation.LogInfo;
import com.renhang.iot.project.entity.Res;
import com.renhang.iot.project.entity.enums.LogInfoOperationType;
import com.renhang.iot.project.entity.param.LogStatistInfoParam;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.LogEntity;
import com.renhang.iot.project.entity.vo.sysInfo.SystemTotalInfo;
import com.renhang.iot.project.service.system.ILogService;
import com.renhang.iot.project.web.BaseController;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 角色 前端控制器
 * </p>
 *
 * @author zhangpenghui123
 * @since 2018-06-21
 */
@Controller
@RequestMapping("/iot/logInfo")
public class LogController extends BaseController {
    private final Logger logger = LoggerFactory.getLogger(getClass());

    @Autowired
    private ILogService logService;
    

    /**
     * 查询所有日志
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/getLogList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getLogList(@RequestBody QueryParam param) {
        try {
            // 查询总记录数
            long count = logService.count(param);
            List<LogEntity> logs = logService.getLogList(param);
            return SUCCESS(new Res(logs, count));
        } catch (Exception e) {
            logger.error("查询所有日志失败，params: {}，errors: {}", JsonEnhancer.toJson(param), e.getMessage());
            return FAILED();
        }
    }
    
    /**
     * 日志导出备份
     * @param param
     * @return
     */
	@SuppressWarnings("rawtypes")
	@LogInfo(name="日志导出备份",logType = LogInfoOperationType.export)
	@RequestMapping(value = "/excelLogData", method = RequestMethod.POST)
	@ResponseBody
    public ResponseEntity<Res>  excelData(HttpServletResponse response,@RequestBody QueryParam param) {
        try {
        	 List<LogEntity> logs = logService.getLogList(param);
        	 String dateStr=DateUtils.formatDate(new Date(),"yyyyMMddHHmmss");
        	 ExtUtils.exportRemoteExcel(logs,"日志导出备份","日志数据",LogEntity.class,"日志导出备份"+dateStr+".xls",response);	
        	 return SUCCESS();
        } catch (Exception e) {
            e.printStackTrace();
            return FAILED();
        }
    }
	
	/**
     * 查询备份日志列表
     *
     * @param request
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="查询备份日志列表",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/getBackupLogInfoList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getBackupLogInfoList(HttpServletRequest request) {
        try {
        	List<JSONObject>list=new ArrayList<JSONObject>();
        	// 确定文件夹路径
        	String saveFileUrl="excel/backups/";
            String folderPath = Constants.configPath + saveFileUrl; //文件夹路径
            // 使用Java的File类来表示该文件夹
            File folder = new File(folderPath);
            // 通过listFiles()方法获取文件夹下的所有文件和子文件夹
            File[] files = folder.listFiles();
            //D:\dataSource\data\politicalUnifiedPlatform\download\excel\backups\日志导出备份20250305143218.xls
            if (files != null) {
                // 遍历并打印出所有文件的名称
                for (File file : files) {
                    if (file.isFile()) {
                    	JSONObject obj = new JSONObject();
                    	String name=file.getName();
                    	long size=file.length();
                    	String dateStr=DateUtils.formatDate(file.lastModified(),"yyyy-MM-dd HH:mm:ss");
                    	String url="/iot/"+saveFileUrl+name;
                    	String path=file.getPath();
                    	obj.put("name", name);
                    	obj.put("size", size);
                    	obj.put("dateStr", dateStr);
                    	obj.put("downUrl", url);
                    	obj.put("path", path);
                    	list.add(obj);
                    }
                }
            } else {
                System.out.println("文件夹是空的或路径无效！");
            }
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
            logger.error("查询备份日志列表失败，{}", e.getMessage());
            return FAILED();
        }
    }
    /**
     * 删除日志备份
     *
     * @param id
     * @return
     */
    @LogInfo(name="删除日志备份",logType = LogInfoOperationType.delete)
    @SuppressWarnings("rawtypes")
	@RequestMapping(value = "/deleteFile", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> deleteFile(@RequestBody QueryParam param) {
        try {
        	Object pathobj=param.getCondition().get("path");
        	if(pathobj==null) {
        		return FAILED("删除失败，传递参数有误");
        	}
        	 // 创建File对象，指向要删除的文件
            File file = new File(pathobj+"");

            // 检查文件是否存在
            if (file.exists()) {
                // 删除文件
                boolean isDeleted = file.delete();
                if (isDeleted) {
                    System.out.println("文件已被删除");
                } else {
                    System.out.println("文件删除失败");
                    return FAILED("文件删除失败");
                }
            } else {
                return FAILED("文件不存在");
            }
            return SUCCESS();
        } catch (Exception e) {
            e.printStackTrace();
            return FAILED();
        }
    }
    
    /**
     * 日志统计条目数
     * @param param
     * @return
     */
	@SuppressWarnings("rawtypes")
	@LogInfo(name="日志统计条目数",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/countStatiscsLogDataInfo", method = RequestMethod.POST)
	@ResponseBody
    public ResponseEntity<Res>  countStatiscsLogDataInfo() {
        try {
        	//今日数量
        	String todayDateStr=DateUtils.getDate();
        	QueryParam param=new QueryParam();
        	param.getCondition().put("startDate", todayDateStr+" 00:00:00");
        	param.getCondition().put("endDate", todayDateStr+" 23:59:59");
        	long data1 = logService.count(param);
        	
        	Date tod=new  Date();
        	Date weeks1=DateUtils.getStartTimeOfCurrentWeek(tod);
        	Date weeks2=DateUtils.getEndTimeOfCurrentWeek(tod);
        	param.getCondition().put("startDate", DateUtils.formatDate(weeks1));
        	param.getCondition().put("endDate", DateUtils.formatDate(weeks2));
        	long data2 = logService.count(param);
        	
        	Date month1=DateUtils.getStartTimeOfCurrentMonth(tod);
        	Date month2=DateUtils.getEndTimeOfCurrentMonth(tod);
        	param.getCondition().put("startDate", DateUtils.formatDate(month1));
        	param.getCondition().put("endDate", DateUtils.formatDate(month2));
        	long data3 = logService.count(param);
        	
        	Date year1=DateUtils.getStartTimeOfCurrentYear(tod);
        	Date year2=DateUtils.getEndTimeOfCurrentYear(tod);
        	param.getCondition().put("startDate", DateUtils.formatDate(year1));
        	param.getCondition().put("endDate", DateUtils.formatDate(year2));
        	long data4 = logService.count(param);
        	
        	System.out.println(weeks2+"==="+month2+"===="+year2);
        	
        	LogStatistInfoParam pa=new LogStatistInfoParam(data1,data2,data3,data4);
        	return SUCCESS(pa);
        } catch (Exception e) {
            e.printStackTrace();
            return FAILED();
        }
    }
	/**
     * 获取系统信息
     * @param param
     * @return
     */
	@SuppressWarnings("rawtypes")
	@LogInfo(name="获取系统信息",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/countStatiscsSystemDataInfo", method = RequestMethod.POST)
	@ResponseBody
    public ResponseEntity<Res>  countStatiscsSystemDataInfo() {
        try {
        	SystemTotalInfo info=new SystemTotalInfo();
        	info.setValueTo();
        	return SUCCESS(info);
        } catch (Exception e) {
            e.printStackTrace();
            return FAILED();
        }
    }
	
	
	
	
	
	
	
	   public static void main(String[] args) {
		   
	  }
	
	
	
	
	
}

