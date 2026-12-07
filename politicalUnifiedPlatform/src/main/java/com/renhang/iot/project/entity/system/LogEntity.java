package com.renhang.iot.project.entity.system;

import java.util.Date;
import java.util.Map;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.renhang.iot.common.util.DateUtils;



/**
 * 接口日志
 * @author zph
 * 创建日期：2020年5月24日
 */
@TableName("s_sys_log")
public class LogEntity extends Model<LogEntity>  {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    /**
     * 日志类型
     */
    @TableField("LOG_TYPE")
    private String logType;
    /**
     * 日志标题
     */
    @TableField("LOG_TITLE")
    private String logTitle;
    /**
     * 请求URL
     */
    @TableField("REQUEST_URI")
    private String requestUri;
    /**
     * 请求方式
     */
    @TableField("REQUEST_METHOD")
    private String requestMethod;
    /**
     * 请求参数
     */
    @TableField("REQUEST_PARAMS")
    private String requestParams;
    /**
     * 修改时间
     */
    @TableField("DIFF_MODIFY_DATA")
    private String diffModifyData;
    /**
     * 客户端地址
     */
    @TableField("REMOTE_ADDR")
    private String remoteAddr;
    /**
     * 服务端地址
     */
    @TableField("SERVER_ADDR")
    private String serverAddr;
    /**
     * 是否异常
     */
    @TableField("IS_EXCEPTION")
    private String isException;
    /**
     * 异常信息
     */
    @TableField("EXCEPTION_INFO")
    private String exceptionInfo;
    /**
     * 接口成功标记,0:成功，1:失败**, 对应isException字段,"否"为成功,"是"为失败
     */
    @TableField("SUCCESS_FLAG")
    private Integer successFlag;
    /**
     * 代理信息
     */
    @TableField("USER_AGENT")
    private String userAgent;
    /**
     * 设备名称
     */
    @TableField("DEVICE_NAME")
    private String deviceName;
    /**
     * 浏览器名称
     */
    @TableField("BROWSER_NAME")
    private String browserName;
    /**
     * 组织代码
     */
    @TableField("CORP_CODE")
    private String corpCode;
    /**
     * 组织名称
     */
    @TableField("CORP_NAME")
    private String corpName;
    /**
     * 是否删除
     */
    @TableField("ENTITY_FLAG")
    private String entityFlag;
    /**
     * 更新时间
     */
    @TableField("UPDATE_DATE")
    private Date updateDate;
    /**
     * 创建时间
     */
    @TableField("CREATE_DATE")
    private Date createDate;
    /**
     * 响应耗时
     */
    @TableField("EXECUTE_TIME")
    private String executeTime;
    /**
     * 返回内容
     */
    @TableField("RESPONSE_BODY")
    private String responseBody;
    /**
     * 定义接口类型, system:系统内部接口, hk:海康接口, dh:大华接口, other:其他接口
     */
    @TableField("interface_type")
    private String interfaceType;
    /**
     * 定义接口功能, normal:普通类型, data:数据接口, other:其他接口
     */
    @TableField("interface_function")
    private String interfaceFunction;
    @TableField(exist = false)
    private String createDateStr;


    @TableField(exist=false)
    private Map<String, String[]> paramsMap; // 操作提交的数据，临时存储用

    @TableField("CREATE_BY")
    private String createBy;
    
    @TableField("CREATE_BY_NAME")
    private String createByName; // 
    
    @TableField("remark")
    private String remark; //


    public Integer getSuccessFlag() {
        return successFlag;
    }

    public void setSuccessFlag(Integer successFlag) {
        this.successFlag = successFlag;
    }
    public String getCorpName() {
        return corpName;
    }

    public void setCorpName(String corpName) {
        this.corpName = corpName;
    }

    public String getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(String responseBody) {
        this.responseBody = responseBody;
    }

    public String getInterfaceType() {
        return interfaceType;
    }

    public void setInterfaceType(String interfaceType) {
        this.interfaceType = interfaceType;
    }

    public String getInterfaceFunction() {
        return interfaceFunction;
    }

    public void setInterfaceFunction(String interfaceFunction) {
        this.interfaceFunction = interfaceFunction;
    }
    
    public String getCreateDateStr() {
        if(this.createDate != null){
            return DateUtils.formatDate(this.createDate, "yyyy-MM-dd HH:mm:ss");
        }
        return createDateStr;
    }

    public void setCreateDateStr(String createDateStr) {
        this.createDateStr = createDateStr;
    }

	

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public Integer  getId() {
		return id;
	}

	public void setId(Integer  id) {
		this.id = id;
	}

	public String getLogType() {
		return logType;
	}

	public void setLogType(String logType) {
		this.logType = logType;
	}

	public String getLogTitle() {
		return logTitle;
	}

	public void setLogTitle(String logTitle) {
		this.logTitle = logTitle;
	}

	public String getRequestUri() {
		return requestUri;
	}

	public void setRequestUri(String requestUri) {
		this.requestUri = requestUri;
	}

	public String getRequestMethod() {
		return requestMethod;
	}

	public void setRequestMethod(String requestMethod) {
		this.requestMethod = requestMethod;
	}

	public String getRequestParams() {
		return requestParams;
	}

	public void setRequestParams(String requestParams) {
		this.requestParams = requestParams;
	}

	public String getDiffModifyData() {
		return diffModifyData;
	}

	public void setDiffModifyData(String diffModifyData) {
		this.diffModifyData = diffModifyData;
	}

	public String getRemoteAddr() {
		return remoteAddr;
	}

	public void setRemoteAddr(String remoteAddr) {
		this.remoteAddr = remoteAddr;
	}

	public String getServerAddr() {
		return serverAddr;
	}

	public void setServerAddr(String serverAddr) {
		this.serverAddr = serverAddr;
	}

	public String getIsException() {
		return isException;
	}

	public void setIsException(String isException) {
		this.isException = isException;
	}

	public String getExceptionInfo() {
		return exceptionInfo;
	}

	public void setExceptionInfo(String exceptionInfo) {
		this.exceptionInfo = exceptionInfo;
	}

	public String getUserAgent() {
		return userAgent;
	}

	public void setUserAgent(String userAgent) {
		this.userAgent = userAgent;
	}

	public String getDeviceName() {
		return deviceName;
	}

	public void setDeviceName(String deviceName) {
		this.deviceName = deviceName;
	}

	public String getBrowserName() {
		return browserName;
	}

	public void setBrowserName(String browserName) {
		this.browserName = browserName;
	}

	public String getCorpCode() {
		return corpCode;
	}

	public void setCorpCode(String corpCode) {
		this.corpCode = corpCode;
	}

	public String getEntityFlag() {
		return entityFlag;
	}

	public void setEntityFlag(String entityFlag) {
		this.entityFlag = entityFlag;
	}

	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}

	public String getExecuteTime() {
		return executeTime;
	}

	public void setExecuteTime(String executeTime) {
		this.executeTime = executeTime;
	}

	public Map<String, String[]> getParamsMap() {
		return paramsMap;
	}

	public void setParamsMap(Map<String, String[]> paramsMap) {
		this.paramsMap = paramsMap;
	}

	public String getCreateBy() {
		return createBy;
	}

	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}

	public String getCreateByName() {
		return createByName;
	}

	public void setCreateByName(String createByName) {
		this.createByName = createByName;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}
}


