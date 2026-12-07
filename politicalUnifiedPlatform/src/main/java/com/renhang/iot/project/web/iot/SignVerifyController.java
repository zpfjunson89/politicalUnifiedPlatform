package com.renhang.iot.project.web.iot;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.alibaba.fastjson.JSONObject;
import com.renhang.iot.common.util.Constants;
import com.renhang.iot.common.util.DateUtils;
import com.renhang.iot.common.util.FileHashServiceUtils;
import com.renhang.iot.common.util.StringUtils;
import com.renhang.iot.common.util.TokenObtainUtils;
import com.renhang.iot.common.util.redis.RedisCache;
import com.renhang.iot.common.util.sign.VerifyUtils;
import com.renhang.iot.project.entity.Res;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.vo.TokenUserVo;
import com.renhang.iot.project.web.BaseController;
import jakarta.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

/**
 * <p>
 * 用户ORG_USER 前端控制器
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-08-06
 */
@Controller
@RequestMapping("/iot/signVerify")
public class SignVerifyController extends BaseController {
	@Autowired
    private VerifyUtils verifyUtils;
	@Autowired
    private TokenObtainUtils tokenObtainUtils;

	@Autowired
	private RedisCache redisCache;
	 
	 
	@Value("${dmControl.path}")
	private String dmControlPath;
	@Value("${dmLog.path}")
	private String dmLogPath;
	 

	 @Autowired
	 private FileHashServiceUtils fileHashServiceUtils;
	/**
     * 解密字段
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/signFieldValue", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> signFieldValue(HttpServletRequest request,@RequestBody QueryParam param) {
        try {
        	TokenUserVo vo = tokenObtainUtils.getUserInfo(request);
            if (vo == null) {
                return FAILED("登录信息不存在，请重新登录");
            }
        	String fieldValue =param.getCondition().get("fieldValue")+"";   
        	if(StringUtils.isnull(fieldValue)) {
        		return FAILED("解密数据为空");
        	}
        	String data=verifyUtils.signEncryptData(fieldValue);
            return SUCCESS(data);
        } catch (Exception e) {
            return FAILED();
        }
    }
    
    /**
     * 解密字段
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/decryptFieldValue", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> decryptFieldValue(HttpServletRequest request,@RequestBody QueryParam param) {
        try {
        	TokenUserVo vo = tokenObtainUtils.getUserInfo(request);
            if (vo == null) {
                return FAILED("登录信息不存在，请重新登录");
            }
        	String fieldValue =param.getCondition().get("fieldValue")+"";   
        	if(StringUtils.isnull(fieldValue)) {
        		return FAILED("解密数据为空");
        	}
        	String data=verifyUtils.verifyDecryptData(fieldValue);
            return SUCCESS(data);
        } catch (Exception e) {
            return FAILED();
        }
    }
    
    /**
     * 签名字段
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/signData", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> signData(HttpServletRequest request,@RequestBody QueryParam param) {
        try {
        	TokenUserVo vo = tokenObtainUtils.getUserInfo(request);
            if (vo == null) {
                return FAILED("登录信息不存在，请重新登录");
            }
        	String content =param.getCondition().get("content")+"";   
        	if(StringUtils.isnull(content)) {
        		return FAILED("签名数据为空");
        	}
        	String data=verifyUtils.signData(content);
        	
            return SUCCESS(data);
        } catch (Exception e) {
            return FAILED();
        }
    }
    
    
    
    /**
     * 验签字段
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/verifyData", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> verifyData(HttpServletRequest request,@RequestBody QueryParam param) {
        try {
        	TokenUserVo vo = tokenObtainUtils.getUserInfo(request);
            if (vo == null) {
                return FAILED("登录信息不存在，请重新登录");
            }
        	String content =param.getCondition().get("content")+"";   
        	if(StringUtils.isnull(content)) {
        		return FAILED("验签原始数据为空");
        	}
        	String signature =param.getCondition().get("signature")+"";   
        	if(StringUtils.isnull(signature)) {
        		return FAILED("验签签名数据为空");
        	}
        	Boolean ff=verifyUtils.verifyData(content,signature);
        	
            return SUCCESS(ff);
        } catch (Exception e) {
            return FAILED();
        }
    }
    
    /**
     * 对服务器文件进行签名
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/signFileInfo", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> signFileInfo(HttpServletRequest request,@RequestBody QueryParam param) {
        try {
        	TokenUserVo vo = tokenObtainUtils.getUserInfo(request);
            if (vo == null) {
                return FAILED("登录信息不存在，请重新登录");
            }
            String fileName =param.getCondition().get("fileName")+"";   
        	String type =param.getCondition().get("type")+"";   
        	if(StringUtils.isnull(type)) {
        		return FAILED("验签类型数据为空");
        	}
        	//main.path=/usr/local/projectRun/
        	String fileId="base";
        	String allPath="";
        	if("log".equals(type)) {
        		fileId="log_file_id";
        		allPath=Constants.configPath+"excel/backups/"+fileName;
        	}else if("program".equals(type)) {
        		fileId="program_file_id";
        		allPath=Constants.mainPath+"politicalUnifiedPlatform-1.0.0.jar";
        	}else if("serviceControl".equals(type)) {//服务器控制权限
        		fileId="serviceControl_file_id";
        		allPath="/etc/passwd";
        	}else if("dmControl".equals(type)) {//数据库控制权限
        		fileId="dmControl_file_id";
        		allPath=dmControlPath;
        	}else if("dmLog".equals(type)) {//数据库执行日志
        		fileId="dmLog_file_id";
        		allPath=dmLogPath;
        	}
        	System.out.println("执行文件路径===="+allPath);
        	File file = new File(allPath); 
        	if (!file.exists()) {// 不存在
        		 return FAILED("执行文件不存在");
        	}
        	String ahash = fileHashServiceUtils.getFileSHA256(allPath);
	      	String signRarData=verifyUtils.signData(ahash);
	      	JSONObject obj=new JSONObject();
	      	obj.put("originalData", ahash);
	      	obj.put("signData", signRarData);
	      	obj.put("path", allPath);
	      	obj.put("fileId", fileId);
	    	obj.put("date", DateUtils.formatDate(new Date(), "yyyy-MM-dd HH:mm:ss"));
	      	redisCache.setCacheMapValue(Constants.SERVICE_File_SIGN_DATA_MAP, fileId,obj);
            return SUCCESS();
        } catch (Exception e) {
        	e.printStackTrace();
            return FAILED();
        }
    }
    
    
    /**
     * 服务器文件签名列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getSignFileInfoList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getSignFileInfoList(HttpServletRequest request) {
        try {
        	TokenUserVo vo = tokenObtainUtils.getUserInfo(request);
            if (vo == null) {
                return FAILED("登录信息不存在，请重新登录");
            }
            List<JSONObject> signList =new ArrayList<JSONObject>();
            Map<String, Object> signMap=redisCache.getCacheMap(Constants.SERVICE_File_SIGN_DATA_MAP);
            if(signMap!=null) {
            	signList = signMap.values().stream()
            	        .filter(value -> value instanceof JSONObject)
            	        .map(value -> (JSONObject) value)
            	        .collect(Collectors.toList());
            }
            return SUCCESS(signList);
        } catch (Exception e) {
            return FAILED();
        }
    }
    
    /**
     * 删除服务器文件签名
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/deleteSignFileInfo", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> deleteSignFileInfo(HttpServletRequest request,@RequestBody QueryParam param) {
        try {
        	TokenUserVo vo = tokenObtainUtils.getUserInfo(request);
            if (vo == null) {
                return FAILED("登录信息不存在，请重新登录");
            }
            String fileId =param.getCondition().get("fileId")+"";
            redisCache.delCacheMapValue(Constants.SERVICE_File_SIGN_DATA_MAP, fileId);
            return SUCCESS();
        } catch (Exception e) {
            return FAILED();
        }
    }
    /**
     * 对服务器文件签名进行验签
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/verifyFileInfo", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> verifyFileInfo(HttpServletRequest request,@RequestBody QueryParam param) {
        try {
        	TokenUserVo vo = tokenObtainUtils.getUserInfo(request);
            if (vo == null) {
                return FAILED("登录信息不存在，请重新登录");
            }
            String originalData =param.getCondition().get("originalData")+"";
            if (StringUtils.isnull(originalData)) {
                return FAILED("原始数据为空不能验签");
            }
            String signData =param.getCondition().get("signData")+"";
            if (StringUtils.isnull(signData)) {
                return FAILED("签名数据为空不能验签");
            }
            Boolean bo=verifyUtils.verifyData(originalData, signData);
            if(bo) {
            	return SUCCESS();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return FAILED();
    }
    
    
    
    
}
