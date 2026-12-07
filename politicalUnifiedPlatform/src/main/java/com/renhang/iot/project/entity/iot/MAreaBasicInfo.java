package com.renhang.iot.project.entity.iot;

import java.util.ArrayList;
import java.util.List;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;

/**
 * <p>
 * 基础区域表
 * </p>
 *
 * @author zph123
 * @since 2023-11-27
 */
@TableName("m_area_basic_info")
public class MAreaBasicInfo extends Model<MAreaBasicInfo> {

    private static final long serialVersionUID = 1L;
    

    public MAreaBasicInfo() {
		super();
	}

	public MAreaBasicInfo(String id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public MAreaBasicInfo(String id, String pid, String name,
			String type, String way) {
		super();
		this.id = id;
		this.pid = pid;
		this.name = name;
	}

	/**
     * 主键
     */
	@TableId(value = "id", type = IdType.INPUT)
    private String id;
    /**
     * 父级
     */
    private String pid;
    /**
     * 名称
     */
    private String name;
    /**
     * 路段开始位置
     */
    @TableField("area_begin")
    private String areaBegin;
    /**
     * 路段结束位置
     */
    @TableField("area_end")
    private String areaEnd;
    /**
     * 类型
     */
    private String type;
    
    /**
     * 排序
     */
    private int sorted;
    
  
    /**
     * 子节点
     */
    @TableField(exist = false)
    private List<MAreaBasicInfo> children = new ArrayList<>();
    public String getId() {
        return id;
    }

    public MAreaBasicInfo setId(String id) {
        this.id = id;
        return this;
    }

    public String getPid() {
        return pid;
    }

    public MAreaBasicInfo setPid(String pid) {
        this.pid = pid;
        return this;
    }

    public String getName() {
        return name;
    }

    public MAreaBasicInfo setName(String name) {
        this.name = name;
        return this;
    }

    public String getAreaBegin() {
        return areaBegin;
    }

    public MAreaBasicInfo setAreaBegin(String areaBegin) {
        this.areaBegin = areaBegin;
        return this;
    }

    public String getAreaEnd() {
        return areaEnd;
    }

    public MAreaBasicInfo setAreaEnd(String areaEnd) {
        this.areaEnd = areaEnd;
        return this;
    }

   
    @Override
    public String toString() {
        return "MAreaBasicInfo{" +
        "id=" + id +
        ", pid=" + pid +
        ", name=" + name +
        ", areaBegin=" + areaBegin +
        ", areaEnd=" + areaEnd +
        "}";
    }

	public List<MAreaBasicInfo> getChildren() {
		return children;
	}

	public void setChildren(List<MAreaBasicInfo> children) {
		this.children = children;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getSorted() {
		return sorted;
	}

	public void setSorted(int sorted) {
		this.sorted = sorted;
	}
}
