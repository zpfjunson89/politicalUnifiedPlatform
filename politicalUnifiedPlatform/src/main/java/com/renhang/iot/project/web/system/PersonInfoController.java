package com.renhang.iot.project.web.system;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.renhang.iot.common.util.JsonEnhancer;
import com.renhang.iot.common.util.sign.VerifyUtils;
import com.renhang.iot.framwork.annotation.LogInfo;
import com.renhang.iot.project.entity.Res;
import com.renhang.iot.project.entity.enums.LogInfoOperationType;
import com.renhang.iot.project.entity.enums.ResultEnum;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.param.UserBatchOperateParam;
import com.renhang.iot.project.entity.system.SDepartmentInfo;
import com.renhang.iot.project.entity.system.SPersonInfo;
import com.renhang.iot.project.entity.system.SUserInfo;
import com.renhang.iot.project.service.system.SDepartmentInfoService;
import com.renhang.iot.project.service.system.SPersonInfoService;
import com.renhang.iot.project.service.system.SUserInfoService;
import com.renhang.iot.project.web.BaseController;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * <p>
 * 人员档案表 前端控制器（A1 组织与人员分离）
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-12-09
 */
@Controller
@RequestMapping("/iot/personInfo")
public class PersonInfoController extends BaseController {

    private final Logger logger = LoggerFactory.getLogger(getClass());

    @Autowired
    private SPersonInfoService personInfoService;
    @Autowired
    private SDepartmentInfoService departmentInfoService;
    @Autowired
    private SUserInfoService userInfoService;
    @Autowired
    private VerifyUtils verifyUtils;

    /**
     * 查询人员列表
     *
     * @param param 条件: name/orgId/includeSubOrg/status/isDeleted
     * @return
     */
    @LogInfo(name = "查询人员列表", logType = LogInfoOperationType.query)
    @SuppressWarnings({"rawtypes", "unchecked"})
    @RequestMapping(value = "/getPersonInfoList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getPersonInfoList(@RequestBody QueryParam param) {
        try {
            Map<String, Object> condition = param.getCondition();
            if (condition == null) {
                condition = new HashMap<>();
                param.setCondition(condition);
            }
            // 默认仅查询未归档数据
            if (condition.get("isDeleted") == null || "".equals(condition.get("isDeleted"))) {
                condition.put("isDeleted", "0");
            }
            // 组织筛选：支持携带子组织
            Object orgId = condition.get("orgId");
            if (orgId != null && StringUtils.isNotBlank(orgId.toString())) {
                if ("1".equals(String.valueOf(condition.get("includeSubOrg")))) {
                    List<String> orgIds = collectSubDeptIds(orgId.toString());
                    condition.put("orgIds", orgIds);
                } else {
                    List<String> orgIds = new ArrayList<>();
                    orgIds.add(orgId.toString());
                    condition.put("orgIds", orgIds);
                }
            }
            long count = personInfoService.count(param);
            List<SPersonInfo> list = personInfoService.getPersonInfoList(param);
            return SUCCESS(new Res(list, count));
        } catch (Exception e) {
            logger.error("查询人员列表失败，params: {}，errors: {}", JsonEnhancer.toJson(param), e.getMessage());
            return FAILED();
        }
    }

    /**
     * 获取人员详情（敏感字段解密，供编辑回显）
     *
     * @param id
     * @return
     */
    @LogInfo(name = "获取人员详情", logType = LogInfoOperationType.query)
    @SuppressWarnings("rawtypes")
    @RequestMapping(value = "/getPersonInfo/{id}", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<Res> getPersonInfo(@PathVariable("id") Long id) {
        try {
            if (null == id) {
                return FAILED(ResultEnum.PARAM_ERROR.getCode(),
                        ResultEnum.PARAM_ERROR.getMessages() + "|人员ID不能为空");
            }
            SPersonInfo person = personInfoService.getById(id);
            if (person == null) {
                return FAILED("人员信息不存在");
            }
            if (StringUtils.isNotBlank(person.getMobile())) {
                person.setMobile(verifyUtils.verifyDecryptData(person.getMobile()));
            }
            if (StringUtils.isNotBlank(person.getIdCard())) {
                person.setIdCard(verifyUtils.verifyDecryptData(person.getIdCard()));
            }
            return SUCCESS(person);
        } catch (Exception e) {
            logger.error("获取人员详情失败，id: {}，errors: {}", id, e.getMessage());
            return FAILED();
        }
    }

    /**
     * 保存或更新人员档案
     *
     * @param person
     * @return
     */
    @LogInfo(name = "保存或更新人员", logType = LogInfoOperationType.insertOrUpdate)
    @SuppressWarnings("rawtypes")
    @RequestMapping(value = "/saveOrUpdatePersonInfo", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> saveOrUpdatePersonInfo(@RequestBody SPersonInfo person) {
        try {
            if (person == null || StringUtils.isBlank(person.getName())) {
                return FAILED(ResultEnum.PARAM_ERROR.getCode(),
                        ResultEnum.PARAM_ERROR.getMessages() + "|人员姓名不能为空");
            }
            Date now = new Date();
            // 人员编号为空时自动生成
            if (StringUtils.isBlank(person.getPersonNo())) {
                person.setPersonNo(generatePersonNo());
            } else {
                SPersonInfo exist = personInfoService.getOne(new QueryWrapper<SPersonInfo>()
                        .eq("person_no", person.getPersonNo())
                        .eq("is_deleted", 0)
                        .ne(person.getId() != null, "id", person.getId()));
                if (exist != null) {
                    return FAILED("人员编号[" + person.getPersonNo() + "]已存在，不能重复");
                }
            }
            // 敏感字段加密存储
            if (StringUtils.isNotBlank(person.getMobile())) {
                person.setMobile(verifyUtils.signEncryptData(person.getMobile()));
            }
            if (StringUtils.isNotBlank(person.getIdCard())) {
                person.setIdCard(verifyUtils.signEncryptData(person.getIdCard()));
            }
            if (person.getId() == null) {
                person.setCreateTime(now);
                person.setUpdateTime(now);
                if (person.getStatus() == null) {
                    person.setStatus("1");
                }
                person.setIsDeleted(0);
                personInfoService.save(person);
            } else {
                SPersonInfo old = personInfoService.getById(person.getId());
                if (old == null) {
                    return FAILED("人员信息不存在");
                }
                person.setUpdateTime(now);
                person.setCreateTime(old.getCreateTime());
                personInfoService.updateById(person);
            }
            return SUCCESS();
        } catch (Exception e) {
            logger.error("保存人员失败，params: {}，errors: {}", JsonEnhancer.toJson(person), e.getMessage());
            return FAILED();
        }
    }

    /**
     * 删除人员（软删，存在关联账号时拒绝）
     *
     * @param id
     * @return
     */
    @LogInfo(name = "删除人员", logType = LogInfoOperationType.delete)
    @SuppressWarnings("rawtypes")
    @RequestMapping(value = "/deletePersonInfo/{id}", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<Res> deletePersonInfo(@PathVariable("id") Long id) {
        try {
            if (null == id) {
                return FAILED(ResultEnum.PARAM_ERROR.getCode(),
                        ResultEnum.PARAM_ERROR.getMessages() + "|人员ID不能为空");
            }
            SPersonInfo person = personInfoService.getById(id);
            if (person == null) {
                return FAILED("人员信息不存在");
            }
            // 存在有效关联账号时不允许删除
            long linked = userInfoService.count(new QueryWrapper<SUserInfo>()
                    .eq("person_id", id)
                    .eq("is_deleted", 0));
            if (linked > 0) {
                return FAILED("该人员存在关联账号，请先解除账号关联后再删除");
            }
            person.setIsDeleted(1);
            person.setUpdateTime(new Date());
            personInfoService.updateById(person);
            return SUCCESS();
        } catch (Exception e) {
            logger.error("删除人员失败，id: {}，errors: {}", id, e.getMessage());
            return FAILED();
        }
    }

    /**
     * 恢复人员（撤销软删）
     *
     * @param id
     * @return
     */
    @LogInfo(name = "恢复人员", logType = LogInfoOperationType.update)
    @SuppressWarnings("rawtypes")
    @RequestMapping(value = "/restorePersonInfo/{id}", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<Res> restorePersonInfo(@PathVariable("id") Long id) {
        try {
            if (null == id) {
                return FAILED(ResultEnum.PARAM_ERROR.getCode(),
                        ResultEnum.PARAM_ERROR.getMessages() + "|人员ID不能为空");
            }
            SPersonInfo person = personInfoService.getById(id);
            if (person == null) {
                return FAILED("人员信息不存在");
            }
            person.setIsDeleted(0);
            person.setUpdateTime(new Date());
            personInfoService.updateById(person);
            return SUCCESS();
        } catch (Exception e) {
            logger.error("恢复人员失败，id: {}，errors: {}", id, e.getMessage());
            return FAILED();
        }
    }

    /**
     * 批量归档人员（is_deleted=1）
     *
     * @param param ids
     * @return
     */
    @LogInfo(name = "批量归档人员", logType = LogInfoOperationType.delete)
    @SuppressWarnings("rawtypes")
    @RequestMapping(value = "/batchArchivePersonInfo", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> batchArchivePersonInfo(@RequestBody UserBatchOperateParam param) {
        try {
            if (param == null || param.getIds() == null || param.getIds().isEmpty()) {
                return FAILED("请选择需要归档的人员");
            }
            SPersonInfo update = new SPersonInfo();
            update.setIsDeleted(1);
            update.setUpdateTime(new Date());
            personInfoService.update(update, new QueryWrapper<SPersonInfo>().in("id", param.getIds()));
            return SUCCESS();
        } catch (Exception e) {
            logger.error("批量归档人员失败，params: {}，errors: {}", JsonEnhancer.toJson(param), e.getMessage());
            return FAILED();
        }
    }

    /**
     * 批量恢复人员（is_deleted=0）
     *
     * @param param ids
     * @return
     */
    @LogInfo(name = "批量恢复人员", logType = LogInfoOperationType.update)
    @SuppressWarnings("rawtypes")
    @RequestMapping(value = "/batchRestorePersonInfo", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> batchRestorePersonInfo(@RequestBody UserBatchOperateParam param) {
        try {
            if (param == null || param.getIds() == null || param.getIds().isEmpty()) {
                return FAILED("请选择需要恢复的人员");
            }
            SPersonInfo update = new SPersonInfo();
            update.setIsDeleted(0);
            update.setUpdateTime(new Date());
            personInfoService.update(update, new QueryWrapper<SPersonInfo>().in("id", param.getIds()));
            return SUCCESS();
        } catch (Exception e) {
            logger.error("批量恢复人员失败，params: {}，errors: {}", JsonEnhancer.toJson(param), e.getMessage());
            return FAILED();
        }
    }

    /**
     * 人员选择项（账号关联人员用）
     *
     * @param param 条件: keyword/ids
     * @return
     */
    @LogInfo(name = "查询人员选择项", logType = LogInfoOperationType.query)
    @SuppressWarnings({"rawtypes"})
    @RequestMapping(value = "/getPersonOptions", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getPersonOptions(@RequestBody QueryParam param) {
        try {
            Map<String, Object> condition = param.getCondition();
            if (condition == null) {
                condition = new HashMap<>();
                param.setCondition(condition);
            }
            if (condition.get("name") == null && condition.get("keyword") != null) {
                condition.put("name", condition.get("keyword"));
            }
            condition.put("isDeleted", "0");
            condition.put("status", "1");
            param.setEnablePaging(true);
            param.setStart(0);
            param.setPageSize(20);
            List<SPersonInfo> list = personInfoService.getPersonInfoList(param);
            return SUCCESS(list);
        } catch (Exception e) {
            logger.error("查询人员选择项失败，params: {}，errors: {}", JsonEnhancer.toJson(param), e.getMessage());
            return FAILED();
        }
    }

    /**
     * 自动生成人员编号：P + yyyyMMdd + 4位序号
     */
    private String generatePersonNo() {
        String prefix = "P" + new SimpleDateFormat("yyyyMMdd").format(new Date());
        long seq = personInfoService.count(new QueryWrapper<SPersonInfo>()
                .likeRight("person_no", prefix)) + 1;
        String no = prefix + String.format("%04d", seq);
        // 极端并发下防重
        while (personInfoService.count(new QueryWrapper<SPersonInfo>().eq("person_no", no)) > 0) {
            seq++;
            no = prefix + String.format("%04d", seq);
        }
        return no;
    }

    /**
     * 收集组织及其全部子组织ID（广度优先）
     */
    private List<String> collectSubDeptIds(String rootId) {
        List<String> result = new ArrayList<>();
        result.add(rootId);
        List<SDepartmentInfo> all = departmentInfoService.list();
        LinkedList<String> queue = new LinkedList<>();
        queue.add(rootId);
        while (!queue.isEmpty()) {
            String current = queue.poll();
            for (SDepartmentInfo dept : all) {
                if (current.equals(dept.getParentId())) {
                    String childId = dept.getId();
                    if (!result.contains(childId)) {
                        result.add(childId);
                        queue.add(childId);
                    }
                }
            }
        }
        return result;
    }
}
