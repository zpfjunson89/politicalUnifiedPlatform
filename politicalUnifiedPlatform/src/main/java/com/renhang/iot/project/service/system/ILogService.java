package com.renhang.iot.project.service.system;
import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.LogEntity;
/**
 * @author 张鹏辉
 * 创建日期：2019年9月9日
 */
public interface ILogService extends IService<LogEntity> {
    /**
     * 保存日志
     * @param entity
     */
   public void insertLog(LogEntity entity);
   /**
    * 查询总记录数
    * @param param
    * @return
    */
   long count(QueryParam param);

   /**
    * 查询日志
    * @param param
    * @return
    */
   List<LogEntity> getLogList(QueryParam param);


}


