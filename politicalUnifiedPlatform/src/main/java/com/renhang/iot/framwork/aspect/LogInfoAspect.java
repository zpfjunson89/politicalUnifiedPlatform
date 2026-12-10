package com.renhang.iot.framwork.aspect;

import eu.bitwalker.useragentutils.UserAgent;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson2.util.DateUtils;
import com.renhang.iot.common.util.ExceptionUtils;
import com.renhang.iot.common.util.IpUtils;
import com.renhang.iot.common.util.JsonEnhancer;
import com.renhang.iot.common.util.StringUtils;
import com.renhang.iot.common.util.TimeUtils;
import com.renhang.iot.common.util.TokenObtainUtils;
import com.renhang.iot.common.util.collect.MapUtils;
import com.renhang.iot.common.util.http.UserAgentUtils;
import com.renhang.iot.framwork.annotation.LogInfo;
import com.renhang.iot.project.entity.enums.LogInfoOperationType;
import com.renhang.iot.project.entity.system.LogEntity;
import com.renhang.iot.project.entity.vo.TokenUserVo;
import com.renhang.iot.project.service.system.ILogService;

import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.*;

/**
 * 接口日志切面
 * @author zph
 * 创建日期：2020-5-24 13:29
 */
@Aspect
@Component
public class LogInfoAspect {
	private final Logger logger = LoggerFactory.getLogger(getClass());
	
	static final Executor executor =new ThreadPoolExecutor(10, Integer.MAX_VALUE,60L, TimeUnit.SECONDS,new SynchronousQueue<>(), Executors.defaultThreadFactory());

	@Autowired
	private ILogService logService;

	@Autowired
	private TokenObtainUtils tokenObtainUtils;
	
	
    // 配置织入点
    @Pointcut("@annotation(com.renhang.iot.framwork.annotation.LogInfo)")
    public void interfaceLogInfoPointCut(){
    }
	/**
	 * 日志记录并执行方法
	 * @param process
	 * @return
	 * @throws Throwable
	 */
	@SuppressWarnings("rawtypes")
	@Around("interfaceLogInfoPointCut()")
	public Object logHandler(ProceedingJoinPoint process) throws Throwable {
		// 记录开始请求时间
		long startTime=System.currentTimeMillis();
		Object result  = null;
		Throwable ex = null;
		try {
			// 实际执行controller 方法
			result = process.proceed();
		} catch (Throwable throwable) {
             ex = throwable;
			 throw  throwable;

		}finally {
			final Object[] args = process.getArgs();
			// servlet 请求详情
			ServletRequestAttributes attributes =  (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
			// 获取请求详情
			HttpServletRequest request = attributes.getRequest();
			String path=request.getServletPath();
			if (!"/error".equals(path)) {   // /error 请求跳过日志记录即可，不动返回值
				// 提前提取用户信息
			    TokenUserVo userVo = null;
			    if (request != null) {
			        userVo = tokenObtainUtils.getUserInfo(request);
			    }
			    final TokenUserVo finalUserVo = userVo; 
				String requestParam = getRequestParam(args,request );
				LogEntity log = builderLogEntity(ex, startTime, requestParam,request,result);
				MethodSignature methodSignature= (MethodSignature) process.getSignature();
				Method method= methodSignature.getMethod();
				Object finalResult = result;
				executor.execute(() -> {
						try {
							LogInfo logInfo = null;
							String logTypeValue="操作";
							if(null != method && method.isAnnotationPresent(LogInfo.class)) {
								logInfo =  method.getAnnotation(LogInfo.class);
								String name=logInfo.name();
								log.setLogTitle(name);
								log.setInterfaceFunction(logInfo.interfaceFunction().name());
								log.setInterfaceType(logInfo.interfaceType().name());
								String logTypeKey=logInfo.logType().name();
								logTypeValue=LogInfoOperationType.getValByKey(logTypeKey);
								log.setCorpName(logInfo.modelName());
							}
							log.setLogType(logTypeValue);
							if(StringUtils.isEmpty(log.getLogTitle())){
								log.setLogTitle("未知接口");
							}
							if(null != method && method.isAnnotationPresent(LogInfo.class)) {
								logInfo = method.getAnnotation(LogInfo.class);
							}
							if(StringUtils.isBlank(log.getRequestUri())){
								logger.error("保存到接口日志记录，无法获取到请求地址 log.getRequestUri");
							}
							buildResultStatus(finalResult, log, logInfo);
							int successFlag = "否".equals(log.getIsException()) ? 0 : 1;
							log.setSuccessFlag(successFlag);
							
							String account="";
							// 使用提前提取的信息，而不是在异步中访问request
			                if (finalUserVo != null) {
			                	account=finalUserVo.getAccount() + "";
			                }
			                log.setCreateBy(account);
		                    log.setCreateByName(account);
		                    //张三 在某时间 操作 某功能
							String remark="账号"+"'"+account+"'"+"在"+DateUtils.format(log.getCreateDate())+"操作"+log.getLogTitle();
							
							log.setRemark(remark);
							// 输出日志
							logService.insertLog(log);
						}catch (Exception e){
							e.printStackTrace();
							logger.error("接口日志插入数据库异常,",e);
						}
				});
			}
			if(result instanceof ErrorDetailModel){
				return ((ErrorDetailModel)result).getResult();
			}
			}
			
		return result;
	}




	

	/**
	 * 获取返回结果
	 * @param result
	 * @param log
	 * @param logInfo
	 */
    @SuppressWarnings("rawtypes")
	private void buildResultStatus(Object result, LogEntity log, LogInfo logInfo){
		if(null != result && log != null &&  "否".equals(log.getIsException())){
			String responseBody = null;
			try {
				responseBody = log.getResponseBody();
				if(null !=logInfo && StringUtils.isNotBlank(responseBody)){
					LogInfo.contentTypeEnum contentType = logInfo.contentType();
					String fieldName = logInfo.checkSuccessFieldName();
					String fieldValue = logInfo.checkSuccessFieldValue();
					if(StringUtils.isBlank(fieldName)){
						return;
					}
					JSONObject object =  JSONObject.parseObject(responseBody);
					//json流
					if(contentType == LogInfo.contentTypeEnum.json){
						 if(StringUtils.isBlank(fieldValue)){
							return;
						}
						if(object.containsKey(fieldName) && fieldValue.equals(object.getString(fieldName))){
							log.setIsException("否");
						}else{
							log.setIsException("是");
							if(result instanceof ErrorDetailModel){
								log.setExceptionInfo(((ErrorDetailModel)result).getErrorDetail());
							}
						}
					}else{
						log.setIsException("是");
						if(result instanceof ErrorDetailModel){
							log.setExceptionInfo(((ErrorDetailModel)result).getErrorDetail());
						}
						//文件下载或者文件流目前是判断是否有该字段，需要注意
						if(object.containsKey(fieldName)){
							if(StringUtils.isNotBlank(fieldValue)){
							   String val = object.getString(fieldName);
							   if(StringUtils.isNotBlank(val) && val.contains(fieldValue.trim())){
								   log.setIsException("否");
							   }
							}else {
								log.setIsException("否");
							}
						}
					}
				}
			}catch (Exception ex){
				ex.printStackTrace();
			}

		}
	}
	/**
	 * 构建日志文件，准备存储数据库
	 * @param throwable
	 * @param startTime
	 * @param requestParam
	 * @param request
	 * @return
	 */
	private LogEntity builderLogEntity(Throwable throwable, long startTime,
										  String requestParam,HttpServletRequest request,
										  Object result ){
		LogEntity log = new LogEntity();
		log.setServerAddr(request.getScheme() + "://" + request.getServerName()
				+ ":" + request.getServerPort());
		log.setRemoteAddr(IpUtils.getRemoteAddr(request));
		UserAgent userAgent = UserAgentUtils.getUserAgent(request);
		if(null != userAgent) {
			log.setDeviceName(userAgent.getOperatingSystem().getName());
			log.setBrowserName(userAgent.getBrowser().getName());
		}
		log.setUserAgent(request.getHeader("User-Agent"));
		log.setRequestUri(StringUtils.abbr(request.getRequestURI(), 255));
		log.setRequestParams(requestParam);
		log.setRequestMethod(request.getMethod());
		log.setIsException(throwable != null ? "是" : "否");
		log.setExceptionInfo(ExceptionUtils.getStackTraceAsString(throwable));
		log.setCreateDate(new Date());
		log.setEntityFlag("1");
		log.setUpdateDate(new Date());
		//计算执行时长
		long endTime = System.currentTimeMillis(); // 2、结束时间
		log.setExecuteTime(TimeUtils.formatDateAgo(endTime - startTime));
		try {
			String responseBody = result+"";
			log.setResponseBody(responseBody);
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return log;
	}


	/**
	 * 获取请求参数
	 * @param args
	 * @param request
	 * @return
	 */
	private String getRequestParam(Object[] args, HttpServletRequest request){
		String paramStr = null;
		if(args != null ){
			for (int i = 0; i < args.length; i++) {
				// 跳过 ServletRequest、ServletResponse 和 MultipartFile
	            if(!(args[i] instanceof ServletRequest) 
	                && !(args[i] instanceof ServletResponse)
	                && !(args[i] instanceof MultipartFile)  // 新增
	                && !(args[i] instanceof Part)) {        // 新增，防止其他文件类型
	                if(args[i]!=null){
	                    paramStr = JsonEnhancer.toJson(args[i]);
	                    break;
	                }
	            }
			}
		}
		if(StringUtils.isBlank(paramStr) && 
				null != request.getParameterMap() && 
				request.getParameterMap().size() > 0){
	        Map<String, String > requestMap = MapUtils.getParameterMap(request);
	        if(null != requestMap) {
	            paramStr = JsonEnhancer.toJson(requestMap);
	        }
	    }
	    return paramStr;
	}


}
