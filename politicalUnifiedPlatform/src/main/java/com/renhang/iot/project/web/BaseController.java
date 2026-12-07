package com.renhang.iot.project.web;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.renhang.iot.common.util.Constants;
import com.renhang.iot.common.util.DateUtils;
import com.renhang.iot.common.util.StringUtils;
import com.renhang.iot.project.entity.Res;
import com.renhang.iot.project.entity.enums.ResultEnum;
import com.renhang.iot.project.entity.iot.MEmergencyPlanRuleInfo;
import com.renhang.iot.project.entity.vo.EmergencyPlanTriggerRuleVo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * 控制层父类
 *
 * @author zhangpenghui
 * @date 18/6/20 16:56
 * @since v1.0.0
 */
public abstract class BaseController {


    public List<String> BASIC_DATA_TYPE;

    public BaseController() {
        this.BASIC_DATA_TYPE = Arrays.asList(new String[]{
                "byte", "short", "int", "long",
                "float", "double",
                "boolean",
                "java.lang.Byte", "java.lang.Short", "java.lang.Integer", "java.lang.Long",
                "java.lang.Float", "java.lang.Double",
                "java.lang.Boolean",
                "class java.lang.Byte", "class java.lang.Short", "class java.lang.Integer", "class java.lang.Long",
                "class java.lang.Float", "class java.lang.Double",
                "class java.lang.Boolean"
        });
    }

 

    /**
     * 成功
     *
     * @return
     */
	@SuppressWarnings("rawtypes")
	public ResponseEntity<Res> SUCCESS() {
        return new ResponseEntity<>(new Res(ResultEnum.SUCCESS.getCode(),
                ResultEnum.SUCCESS.getMessages()), HttpStatus.OK);
    }

    /**
     * 成功
     *
     * @return
     */
    @SuppressWarnings("rawtypes")
	protected <T> ResponseEntity<Res> SUCCESS(Res<T> res) {

        res.setCode(ResultEnum.SUCCESS.getCode());
        res.setMessages(ResultEnum.SUCCESS.getMessages());

        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    /**
     * 成功
     *
     * @return
     */
    @SuppressWarnings({ "unchecked", "rawtypes" })
	public ResponseEntity<Res> SUCCESS(Object o) {
        return new ResponseEntity<>(new Res(ResultEnum.SUCCESS.getCode(),
                ResultEnum.SUCCESS.getMessages(), o), HttpStatus.OK);
    }

    /**
     * 失败
     *
     * @return
     */
    @SuppressWarnings("rawtypes")
	public ResponseEntity<Res> FAILED() {
        return new ResponseEntity<>(new Res(ResultEnum.SYSTEM_ERROR.getCode(),
                ResultEnum.SYSTEM_ERROR.getMessages()), HttpStatus.OK);
    }
    /**
     * 失败
     *
     * @return
     */
    @SuppressWarnings("rawtypes")
	public ResponseEntity<Res> FAILED(String meessage) {
        return new ResponseEntity<>(new Res(ResultEnum.SYSTEM_ERROR.getCode(),meessage), HttpStatus.OK);
    }

    /**
     * 重载 失败
     *
     * @param code
     * @param message
     * @return
     */
    @SuppressWarnings("rawtypes")
	public ResponseEntity<Res> FAILED(Integer code, String message) {
        return new ResponseEntity<>(new Res(code, message), HttpStatus.OK);
    }
    /**
     * 辅助方法：解析排序值
     * @param sorted 排序字符串
     * @return 排序整数值
     */
	protected  int parseSortValue(String sorted) {
        if (sorted == null || sorted.trim().isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(sorted.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
	
	
	protected EmergencyPlanTriggerRuleVo convertRuleToVo(MEmergencyPlanRuleInfo rule) {
	    	EmergencyPlanTriggerRuleVo vo = new EmergencyPlanTriggerRuleVo();
	        vo.setId(rule.getId());
	        vo.setPlanId(rule.getPlanId());
	        vo.setPlanName(rule.getPlanName());
	        vo.setPlanCode(rule.getPlanCode());
	        vo.setEventType(rule.getEventType());
	        vo.setPriority(rule.getPriority());
	        vo.setIsAutoPush(rule.getIsAutoPush());
	        
	        // 解析trigger_rule
	        if (StringUtils.isNotBlank(rule.getTriggerRule())) {
	            JSONObject triggerRule = JSON.parseObject(rule.getTriggerRule());
	            vo.setOperator(triggerRule.getString("operator"));
	            vo.setThreshold(triggerRule.getDouble("threshold"));
	            vo.setUnit(triggerRule.getString("unit"));
	            vo.setDescription(triggerRule.getString("description"));
	        }
	        return vo;
	}
	/**
     * 辅助方法：保持文件
     * @param MultipartFile 
     * @return JSONObject
     */
	public JSONObject saveCommonFile(MultipartFile file,String mpath){
		try {
			if (file == null || file.isEmpty()) {
	            return null;
	        }
	        String originalName = file.getOriginalFilename();
	        String ext = "";
	        if (originalName != null && originalName.contains(".")) {
	            ext = originalName.substring(originalName.lastIndexOf("."));
	        }
	        // 按日期分目录
	        String datePath = DateUtils.parseDateToStr("yyyyMMdd", new Date());
	        String newFileName = UUID.randomUUID().toString().replace("-", "") + ext;
	        String basePath = mpath+ datePath + "/";
	        String dirPath = Constants.configPath +basePath;
	        File dir = new File(dirPath);
	        if (!dir.exists()) {
	            dir.mkdirs();
	        }
	        File dest = new File(dirPath + newFileName);
	        file.transferTo(dest);

	        JSONObject result = new JSONObject();
	        result.put("fileName", originalName);
	        result.put("filePath", basePath + newFileName);
	        result.put("fileSize", file.getSize());
	        result.put("fileType", ext.replace(".", "").toLowerCase());
	        return result;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
