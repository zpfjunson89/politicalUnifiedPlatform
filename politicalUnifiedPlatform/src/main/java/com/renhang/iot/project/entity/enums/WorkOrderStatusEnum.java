package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 工单状态枚举（含状态流转规则）
 */
public enum WorkOrderStatusEnum {
    
    STATUS_00("00", "待派单", "01", "09"), // 待派单→待接单01/撤销09
    STATUS_01("01", "待接单", "02", "09"),// 待接单→处置中02/撤销09
    STATUS_02("02", "处置中", "03"),     // 处置中→待核查03
    STATUS_03("03", "待核查", "02", "08", "09"), // 待核查→结案08/驳回02/撤销09
    STATUS_08("08", "已结案"),
    STATUS_09("09", "已撤销");

    private String key;
    private String val;
    private Set<String> allowedTargets;  // 允许流转到的目标状态

    WorkOrderStatusEnum(String key, String val, String... allowedTargets) {
        this.key = key;
        this.val = val;
        this.allowedTargets = new HashSet<>(Arrays.asList(allowedTargets));
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getVal() {
        return val;
    }

    public void setVal(String val) {
        this.val = val;
    }
    public Set<String> getAllowedTargets() {
		return allowedTargets;
	}
	public void setAllowedTargets(Set<String> allowedTargets) {
		this.allowedTargets = allowedTargets;
	}
	
	
	public static String getValByKey(String key) {
        for (WorkOrderStatusEnum enums : WorkOrderStatusEnum.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        for (WorkOrderStatusEnum enums : WorkOrderStatusEnum.values()) {
            KeyValueVo vo = new KeyValueVo(enums.key, enums.val);
            list.add(vo);
        }
        return list;
    }
    public static List<KeyValueVo> getRepairStatusList() {
        List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        KeyValueVo vo1 = new KeyValueVo(WorkOrderStatusEnum.STATUS_01.key, WorkOrderStatusEnum.STATUS_01.val);
        KeyValueVo vo2 = new KeyValueVo(WorkOrderStatusEnum.STATUS_02.key, WorkOrderStatusEnum.STATUS_02.val);
        list.add(vo1);
        list.add(vo2);
        return list;
    }

    
    /**
     * 判断是否可以流转到目标状态
     */
    public boolean canTransitionTo(String targetStatus) {
        return allowedTargets.contains(targetStatus);
    }

    /**
     * 校验状态流转是否合法
     * @throws BusinessException 如果不合法
     */
    public String checkTransition(String targetStatus) {
        if (!canTransitionTo(targetStatus)) {
            return String.format(
                    "状态流转不允许：%s → %s", this.getVal(), getValByKey(targetStatus));
        }
        return "";
    }

    /**
     * 根据key获取枚举
     */
    public static WorkOrderStatusEnum  getEnumByKey(String key) {
        for (WorkOrderStatusEnum enums : WorkOrderStatusEnum.values()) {
            if (enums.key.equals(key)) {
                return enums;
            }
        }
        return null;
    }
}