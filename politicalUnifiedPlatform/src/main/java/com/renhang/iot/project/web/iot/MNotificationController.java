package com.renhang.iot.project.web.iot;

import com.alibaba.fastjson.JSONObject;
import com.renhang.iot.common.util.Constants;
import com.renhang.iot.common.util.StringUtils;
import com.renhang.iot.common.util.TokenObtainUtils;
import com.renhang.iot.framwork.annotation.LogInfo;
import com.renhang.iot.project.entity.Res;
import com.renhang.iot.project.entity.enums.LogInfoOperationType;
import com.renhang.iot.project.entity.enums.ResultEnum;
import com.renhang.iot.project.entity.iot.MNotificationInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.vo.NotificationSendVo;
import com.renhang.iot.project.entity.vo.TokenUserVo;
import com.renhang.iot.project.service.iot.MNotificationInfoService;
import com.renhang.iot.project.web.BaseController;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 通知管理 前端控制器
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-03-20
 */
@Controller
@RequestMapping("/iot/notification")
public class MNotificationController extends BaseController {

    @Autowired
    private MNotificationInfoService notificationService;

    @Autowired
	private TokenObtainUtils tokenObtainUtils;
    /**
     * 通知列表（分页）
     */
    @LogInfo(name = "查询通知列表", logType = LogInfoOperationType.query)
    @SuppressWarnings({"rawtypes", "unchecked"})
    @RequestMapping(value = "/getNotificationList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getNotificationList(HttpServletRequest request,
                   @RequestBody QueryParam param) {
        try {
            TokenUserVo tokenUser = tokenObtainUtils.getUserInfo(request);
            if (tokenUser == null) {
                return FAILED();
            }
            List<MNotificationInfo> list = notificationService.getNotificationList(param);
            long count = notificationService.getNotificationCount(param);
            return SUCCESS(new Res(list, count));
        } catch (Exception e) {
            e.printStackTrace();
            return FAILED();
        }
    }

    /**
     * 发送通知
     */
    @LogInfo(name = "发送通知", logType = LogInfoOperationType.insert)
    @SuppressWarnings({"rawtypes"})
    @RequestMapping(value = "/sendNotification", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> sendNotification(HttpServletRequest request,
                                                @RequestBody NotificationSendVo notificationVo) {
        try {
            TokenUserVo tokenUser = tokenObtainUtils.getUserInfo(request);
            if (tokenUser == null) {
                return FAILED();
            }
            if (StringUtils.isBlank(notificationVo.getTitle())) {
                return FAILED("标题不能为空");
            }
            // 校验接收对象
            NotificationSendVo.ReceiverScope scope = notificationVo.getReceivers();
            boolean validScope = scope != null &&
                    (Boolean.TRUE.equals(scope.getSendToAll())
                            || (scope.getDepartmentList() != null && !scope.getDepartmentList().isEmpty())
                            || (scope.getRoleList() != null && !scope.getRoleList().isEmpty())
                            || (scope.getUserList() != null && !scope.getUserList().isEmpty()));
            if (!validScope) {
                return FAILED("请选择接收对象");
            }
            Map<String, Object> result = notificationService.sendNotification(
            		notificationVo, tokenUser);
            return SUCCESS(result);
        } catch (Exception e) {
            e.printStackTrace();
            return FAILED();
        }
    }

    /**
     * 通知详情
     */
    @LogInfo(name = "获取通知详情", logType = LogInfoOperationType.query)
    @SuppressWarnings({"rawtypes"})
    @RequestMapping(value = "/getNotificationDetail/{id}", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<Res> getNotificationDetail(HttpServletRequest request,
                                                     @PathVariable("id") Long id) {
        try {
            if (id == null) {
                return FAILED(ResultEnum.PARAM_ERROR.getCode(),
                        ResultEnum.PARAM_ERROR.getMessages() + "|通知ID不能为空");
            }
            TokenUserVo tokenUser = tokenObtainUtils.getUserInfo(request);
            if (tokenUser == null) {
                return FAILED();
            }
            MNotificationInfo ent = notificationService.getNotificationDetail(id, tokenUser.getId());
            if (ent == null) {
                return FAILED(ResultEnum.PARAM_ERROR.getCode(),
                        ResultEnum.PARAM_ERROR.getMessages() + "|通知不存在");
            }
            return SUCCESS(ent);
        } catch (Exception e) {
            e.printStackTrace();
            return FAILED();
        }
    }
    
    
    
    


  
    /**
     * 撤回通知
     */
    @LogInfo(name = "撤回通知", logType = LogInfoOperationType.update)
    @SuppressWarnings({"rawtypes"})
    @RequestMapping(value = "/recallNotification/{id}", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> recallNotification(HttpServletRequest request,
                                                  @PathVariable("id") Long id) {
        try {
            TokenUserVo tokenUser = tokenObtainUtils.getUserInfo(request);
            if (tokenUser == null) {
                return FAILED();
            }
            boolean ok = notificationService.recallNotification(id, tokenUser.getId());
            if (!ok) {
                return FAILED("撤回失败，无权限或通知不存在");
            }
            return SUCCESS();
        } catch (Exception e) {
            e.printStackTrace();
            return FAILED();
        }
    }

    /**
     * 上传附件
     */
    @LogInfo(name = "上传通知附件", logType = LogInfoOperationType.insert)
    @SuppressWarnings({"rawtypes"})
    @RequestMapping(value = "/uploadFile", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> uploadFile(HttpServletRequest request,
                                          @RequestParam("file") MultipartFile file) {
        try {
            TokenUserVo tokenUser = tokenObtainUtils.getUserInfo(request);
            if (tokenUser == null) {
                return FAILED();
            }
            if (file == null || file.isEmpty()) {
                return FAILED("上传文件不能为空");
            }
            JSONObject result =saveCommonFile(file,"file/notification/");
            if(result!=null) {
            	return SUCCESS(result);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return FAILED();
    }
    /**
     * 附件下载
     */
    @LogInfo(name = "下载通知附件", logType = LogInfoOperationType.query)
    @RequestMapping(value = "/downloadFile", method = RequestMethod.GET)
    public void downloadFile(HttpServletRequest request,
                             HttpServletResponse response,
                             @RequestParam("filePath") String filePath) {
        try {
            if (StringUtils.isBlank(filePath)) {
                return;
            }
            File file = new File(Constants.configPath + filePath);
            if (!file.exists()) {
                response.setStatus(404);
                return;
            }
            String fileName = file.getName();
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition",
                    "attachment; filename=" + java.net.URLEncoder.encode(fileName, "UTF-8"));
            try (java.io.InputStream in = new java.io.FileInputStream(file);
                 java.io.OutputStream out = response.getOutputStream()) {
                byte[] buffer = new byte[8192];
                int len;
                while ((len = in.read(buffer)) != -1) {
                    out.write(buffer, 0, len);
                }
                out.flush();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @SuppressWarnings("rawtypes")
	@LogInfo(name = "获取通知阅读统计", logType = LogInfoOperationType.query)
    @RequestMapping(value = "/getReadStatistics/{id}", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<Res> getReadStatistics(HttpServletRequest request,
                                                 @PathVariable("id") Long id) {
        try {
            TokenUserVo tokenUser = tokenObtainUtils.getUserInfo(request);
            if (tokenUser == null) return FAILED();
            Map<String, Object> map=notificationService.getReadStatistics(id);
            return SUCCESS(map);
        } catch (Exception e) {
            e.printStackTrace();
            return FAILED();
        }
    }
    
}