package com.renhang.iot.project.entity.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.MenuType;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 菜单表
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-01-21
 */
@TableName("s_menu_info")
public class SMenuInfo implements Serializable {

    private static final long serialVersionUID = 1L;
    

      public SMenuInfo() {
		super();
	}
      

	public SMenuInfo(Integer id, String name) {
		super();
		this.id = id;
		this.name = name;
	}


	/**
     * 主键
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

      /**
     * 权限名称
     */
      @TableField("name")
    private String name;

      /**
     * 菜单路径
     */
      @TableField("path")
    private String path;

      /**
     * 菜单图标
     */
      @TableField("icon")
    private String icon;

      /**
     * 父级菜单
     */
      @TableField("pid")
    private Integer pid;

      /**
     * 菜单顺序
     */
      @TableField("sorted")
    private String sorted;

      /**
     * 菜单类型
     */
    @TableField("type")
    private String type;
    @TableField(exist=false)
    private String typeName;
      /**
       * 菜单描述
       */
    @TableField("describe")
    private String describe;
      
      /**
       * 子节点
       */
    @TableField(exist = false)
    private List<SMenuInfo> children = new ArrayList<SMenuInfo>();
      
      /**
       * 是否含有子节点
       */
    @TableField(exist = false)
    private boolean hasChildren;
      
    
    public Integer getId() {
        return id;
    }

      public void setId(Integer id) {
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
    
    public String getIcon() {
        return icon;
    }

      public void setIcon(String icon) {
          this.icon = icon;
      }
    
    public Integer getPid() {
        return pid;
    }

      public void setPid(Integer pid) {
          this.pid = pid;
      }
    
    public String getSorted() {
        return sorted;
    }

      public void setSorted(String sorted) {
          this.sorted = sorted;
      }
    
    public String getType() {
        return type;
    }

      public void setType(String type) {
          this.type = type;
      }

    @Override
    public String toString() {
        return "SMenuInfo{" +
              "id = " + id +
                  ", name = " + name +
                  ", path = " + path +
                  ", icon = " + icon +
                  ", pid = " + pid +
                  ", sorted = " + sorted +
                  ", type = " + type +
              "}";
    }

	public List<SMenuInfo> getChildren() {
		return children;
	}

	public void setChildren(List<SMenuInfo> children) {
		this.children = children;
	}

	public boolean isHasChildren() {
		return hasChildren;
	}

	public void setHasChildren(boolean hasChildren) {
		this.hasChildren = hasChildren;
	}


	public String getDescribe() {
		return describe;
	}


	public void setDescribe(String describe) {
		this.describe = describe;
	}


	public String getTypeName() {
		return MenuType.getValByKey(getType());
	}


	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}
}
