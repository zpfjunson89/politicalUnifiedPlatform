package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

/**
 * <p>
 * 场景和标签实体表
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-25
 */
@TableName("m_scene_tag_info")
public class MSceneTagInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      /**
     * 主键
     */
      @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

      /**
     * 父级
     */
      @TableField("pid")
    private String pid;

      /**
     * 名称
     */
      @TableField("name")
    private String name;

      /**
     * 备注
     */
      @TableField("remark")
    private String remark;

      /**
     * 类型：01场景、02标签
     */
      @TableField("type")
    private String type;

      /**
     * 排序
     */
      @TableField("sorted")
    private Integer sorted;
    
    public String getId() {
        return id;
    }

      public void setId(String id) {
          this.id = id;
      }
    
    public String getPid() {
        return pid;
    }

      public void setPid(String pid) {
          this.pid = pid;
      }
    
    public String getName() {
        return name;
    }

      public void setName(String name) {
          this.name = name;
      }
    
    public String getRemark() {
        return remark;
    }

      public void setRemark(String remark) {
          this.remark = remark;
      }
    
    public String getType() {
        return type;
    }

      public void setType(String type) {
          this.type = type;
      }
    
    public Integer getSorted() {
        return sorted;
    }

      public void setSorted(Integer sorted) {
          this.sorted = sorted;
      }

    @Override
    public String toString() {
        return "MSceneTagInfo{" +
              "id = " + id +
                  ", pid = " + pid +
                  ", name = " + name +
                  ", remark = " + remark +
                  ", type = " + type +
                  ", sorted = " + sorted +
              "}";
    }
}
