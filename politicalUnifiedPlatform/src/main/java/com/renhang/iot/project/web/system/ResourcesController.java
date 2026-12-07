package com.renhang.iot.project.web.system;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.renhang.iot.framwork.annotation.LogInfo;
import com.renhang.iot.project.entity.Res;
import com.renhang.iot.project.entity.enums.LogInfoOperationType;
import com.renhang.iot.project.entity.param.SystemFileInfo;
import com.renhang.iot.project.service.iot.TCommonInfoService;
import com.renhang.iot.project.web.BaseController;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 资源 前端控制器
 * </p>
 *
 * @author zhangpenghui123
 * @since 2018-06-21
 */
@Controller
@RequestMapping("/iot/resources")
public class ResourcesController extends BaseController {
    private final Logger logger = LoggerFactory.getLogger(getClass());

    @Autowired
    private TCommonInfoService commonInfoService;
    @Value("${main.path}")
    private String baseDir;
    /**
     * 系统文件查询
     * @param param
     * @return
     */
	@SuppressWarnings("rawtypes")
	@LogInfo(name="系统文件查询",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/fileList", method = RequestMethod.POST)
	@ResponseBody
    public ResponseEntity<Res>  fileList(@RequestBody SystemFileInfo fileInfo) {
		logger.debug("系统文件查询===============");
        try {
        	System.out.println("path==="+fileInfo.getPath());
        	List<SystemFileInfo>list=commonInfoService.listFiles(fileInfo.getPath());
        	return SUCCESS(list);
        } catch (Exception e) {
            e.printStackTrace();
            return FAILED();
        }
    }

	 /**
     * 下载文件
     * @param param
     * @return
     */
	@LogInfo(name="下载文件",logType = LogInfoOperationType.export)
	@RequestMapping(value = "/download", method = RequestMethod.POST)
	@ResponseBody
    public ResponseEntity<Resource> downloadFile(@RequestBody SystemFileInfo fileInfo) {
        try {
        	String path=fileInfo.getPath();
        	String name=fileInfo.getName();
        	if(StringUtils.isEmpty(path)) {
        		path=baseDir;
        	}else {
        		path=baseDir+path;
        	}
            // 构建文件路径
            Path filePath = Paths.get(path).resolve(name).normalize();
            Resource resource = new UrlResource(filePath.toUri());

            // 检查文件是否存在
            if (resource.exists() || resource.isReadable()) {
                return ResponseEntity.ok()
                        .contentType(MediaType.APPLICATION_OCTET_STREAM)
                        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
                        .body(resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
	 /**
     * 删除文件
     * @param param
     * @return
     */
	@SuppressWarnings("rawtypes")
	@LogInfo(name="删除文件",logType = LogInfoOperationType.delete)
	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	@ResponseBody
    public ResponseEntity<Res> deleteFile(@RequestBody SystemFileInfo fileInfo) {
        try {
        	String path=fileInfo.getPath();
        	String name=fileInfo.getName();
        	if(StringUtils.isEmpty(path)) {
        		path=baseDir;
        	}else {
        		path=baseDir+path;
        	}
            // 构建文件路径
            Path filePath = Paths.get(path).resolve(name).normalize();
            File file = filePath.toFile();

            // 检查文件是否存在
            if (file.exists()) {
                if (file.delete()) {
                	return SUCCESS();
                } else {
                	return FAILED();
                }
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return FAILED();
        }
    }
	
    /**
     * 上传文件
     * @param param
     * @return
     */
	@SuppressWarnings("rawtypes")
	@LogInfo(name="上传文件",logType = LogInfoOperationType.insert)
	@RequestMapping(value = "/upload", method = RequestMethod.POST)
	@ResponseBody
    public ResponseEntity<Res> uploadFile(@RequestParam("file") MultipartFile file,@RequestParam("path") String path) {
        if (file.isEmpty()) {
            return FAILED("文件为空，请选择文件上传");
        }
    	if(StringUtils.isEmpty(path)) {
    		path=baseDir;
    	}else {
    		path=baseDir+path;
    	}
        try {
            // 确保上传目录存在
            File uploadDir = new File(path);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            // 获取文件原始名称
            String fileName = file.getOriginalFilename();
            // 构建文件保存路径
            Path filePath = Paths.get(path, fileName);

            // 保存文件到指定目录
            Files.copy(file.getInputStream(), filePath);

            return SUCCESS();
        } catch (IOException e) {
            e.printStackTrace();
            return FAILED();
        }
    }
}

