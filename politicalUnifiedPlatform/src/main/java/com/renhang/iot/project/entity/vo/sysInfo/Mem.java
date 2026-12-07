package com.renhang.iot.project.entity.vo.sysInfo;

import com.renhang.iot.common.util.ArithUtils;

/**
 * 內存相关信息
 *
 * @author:
 */

public class Mem {
    /**
     * 内存总量
     */
    private double total;

    /**
     * 已用内存
     */
    private double used;

    /**
     * 剩余内存
     */
    private double free;

    public double getTotal() {
        return ArithUtils.div(total, (1024 * 1024 * 1024), 2);
    }

    public double getUsed() {
        return ArithUtils.div(used, (1024 * 1024 * 1024), 2);
    }

    public double getFree() {
        return ArithUtils.div(free, (1024 * 1024 * 1024), 2);
    }

    public double getUsage() {
        return ArithUtils.mul(ArithUtils.div(used, total, 4), 100);
    }

	public void setTotal(double total) {
		this.total = total;
	}

	public void setUsed(double used) {
		this.used = used;
	}

	public void setFree(double free) {
		this.free = free;
	}
}
