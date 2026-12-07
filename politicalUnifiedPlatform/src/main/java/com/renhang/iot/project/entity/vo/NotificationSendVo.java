package com.renhang.iot.project.entity.vo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 通知发送VO
 */
public class NotificationSendVo {

    private String title;
    private String content;
    /** 通知类型：1-普通，2-重要，3-紧急 */
    private Integer notifyType;
    /** 优先级：1-低，2-中，3-高 */
    private Integer priority;

    private Date expireTime;

    /** 状态：0-草稿，1-发送 */
    private Integer status;

    /** 接收范围 */
    private ReceiverScope receivers;

    /** 附件列表 */
    private List<AttachmentItem> attachments = new ArrayList<>();

    // ================= 内部类 =================

    public static class ReceiverScope {
        /** 是否发送给全部 */
        private Boolean sendToAll = false;
        /** 部门列表 */
        private List<DeptItem> departmentList = new ArrayList<>();
        /** 角色列表 */
        private List<RoleItem> roleList = new ArrayList<>();
        /** 人员列表 */
        private List<UserItem> userList = new ArrayList<>();
		public Boolean getSendToAll() {
			return sendToAll;
		}
		public void setSendToAll(Boolean sendToAll) {
			this.sendToAll = sendToAll;
		}
		public List<DeptItem> getDepartmentList() {
			return departmentList;
		}
		public void setDepartmentList(List<DeptItem> departmentList) {
			this.departmentList = departmentList;
		}
		public List<RoleItem> getRoleList() {
			return roleList;
		}
		public void setRoleList(List<RoleItem> roleList) {
			this.roleList = roleList;
		}
		public List<UserItem> getUserList() {
			return userList;
		}
		public void setUserList(List<UserItem> userList) {
			this.userList = userList;
		}
        
    }

    public static class DeptItem {
        private String id;
        private String name;
        private String path;
        private Boolean includeSubDept = true;
		public String getId() {
			return id;
		}
		public void setId(String id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getPath() {
			return path;
		}
		public void setPath(String path) {
			this.path = path;
		}
		public Boolean getIncludeSubDept() {
			return includeSubDept;
		}
		public void setIncludeSubDept(Boolean includeSubDept) {
			this.includeSubDept = includeSubDept;
		}
        
    }

    public static class RoleItem {

        private String name;
        private String code;

		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getCode() {
			return code;
		}
		public void setCode(String code) {
			this.code = code;
		}
        
    }

    public static class UserItem {
        private String id;
        private String name;
        private String deptId;
        private String deptName;
		public String getId() {
			return id;
		}
		public void setId(String id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getDeptId() {
			return deptId;
		}
		public void setDeptId(String deptId) {
			this.deptId = deptId;
		}
		public String getDeptName() {
			return deptName;
		}
		public void setDeptName(String deptName) {
			this.deptName = deptName;
		}
        
    }

    public static class AttachmentItem {
        private String fileName;
        private String filePath;
        private Long fileSize;
        private String fileType;
		public String getFileName() {
			return fileName;
		}
		public void setFileName(String fileName) {
			this.fileName = fileName;
		}
		public String getFilePath() {
			return filePath;
		}
		public void setFilePath(String filePath) {
			this.filePath = filePath;
		}
		public Long getFileSize() {
			return fileSize;
		}
		public void setFileSize(Long fileSize) {
			this.fileSize = fileSize;
		}
		public String getFileType() {
			return fileType;
		}
		public void setFileType(String fileType) {
			this.fileType = fileType;
		}
        
    }

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public Integer getNotifyType() {
		return notifyType;
	}

	public void setNotifyType(Integer notifyType) {
		this.notifyType = notifyType;
	}

	public Integer getPriority() {
		return priority;
	}

	public void setPriority(Integer priority) {
		this.priority = priority;
	}

	public Date getExpireTime() {
		return expireTime;
	}

	public void setExpireTime(Date expireTime) {
		this.expireTime = expireTime;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public ReceiverScope getReceivers() {
		return receivers;
	}

	public void setReceivers(ReceiverScope receivers) {
		this.receivers = receivers;
	}

	public List<AttachmentItem> getAttachments() {
		return attachments;
	}

	public void setAttachments(List<AttachmentItem> attachments) {
		this.attachments = attachments;
	}
    
}