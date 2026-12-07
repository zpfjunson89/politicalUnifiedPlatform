package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

/**
 * <p>
 * 场景设备关联表
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-25
 */
@TableName("m_scene_related_info")
public class MSceneRelatedInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      /**
     * 主键
     */
      @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

      /**
     * 场景id
     */
      @TableField("scene_id")
    private String sceneId;

      /**
     * 设备id
     */
      @TableField("device_id")
    private String deviceId;
    
    public String getId() {
        return id;
    }

      public void setId(String id) {
          this.id = id;
      }
    
    public String getSceneId() {
        return sceneId;
    }

      public void setSceneId(String sceneId) {
          this.sceneId = sceneId;
      }
    
    public String getDeviceId() {
        return deviceId;
    }

      public void setDeviceId(String deviceId) {
          this.deviceId = deviceId;
      }

    @Override
    public String toString() {
        return "MSceneRelatedInfo{" +
              "id = " + id +
                  ", sceneId = " + sceneId +
                  ", deviceId = " + deviceId +
              "}";
    }
}
