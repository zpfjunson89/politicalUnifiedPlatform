package com.renhang.iot.project.service.system;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.param.RelateInfoDeleteParam;
import com.renhang.iot.project.entity.system.SUserExcludeInfo;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 用户排除菜单权限和操作权限表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-04-23
 */
public interface SUserExcludeInfoService extends IService<SUserExcludeInfo> {
	/**
    * 查询总记录数
    * @param param
    * @return
    */
   long count(QueryParam param);

   /**
    * 查询列表
    * @param param
    * @return
    */
   List<SUserExcludeInfo> getUserExcludeInfoList(QueryParam param);
   /**
     * 删除用户排除
     *
     * @param param
     * @return
     */
  void deleteUserExcludeInfo(RelateInfoDeleteParam param);
}
