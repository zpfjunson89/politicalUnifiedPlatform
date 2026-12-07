package com.renhang.iot.project.entity.param;
import java.io.Serializable;

/**
 * 系统文件参数
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */

public class SystemFileInfo implements Serializable{

	private static final long serialVersionUID = 1L;
		
	public SystemFileInfo() {
		super();
	}

	private String name; // 文件或文件夹名称
    private String path; // 文件或文件夹路径
    private String directory; // 是否为文件夹
    private long size; // 文件大小（如果是文件夹，则为0）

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
	
	public long getSize() {
		return size;
	}
	public void setSize(long size) {
		this.size = size;
	}
	public String getDirectory() {
		return directory;
	}
	public void setDirectory(String directory) {
		this.directory = directory;
	}
    
    
	
}
