package com.renhang.iot.project.entity.vo.sysInfo;

import com.renhang.iot.common.util.ArithUtils;

/**
 * CPU相关信息
 *
 * @author:
 */

public class Cpu {
    /**
     * 核心数
     */
    private int cpuNum;

    /**
     * CPU总的使用率
     */
    private double total;

    /**
     * CPU系统使用率
     */
    private double sys;

    /**
     * CPU用户使用率
     */
    private double used;

    /**
     * CPU当前等待率
     */
    private double wait;

    /**
     * CPU当前空闲率
     */
    private double free;

    public double getTotal() {
        return ArithUtils.round(ArithUtils.mul(total, 100), 2);
    }

    public double getSys() {
        return ArithUtils.round(ArithUtils.mul(sys / total, 100), 2);
    }

    public double getUsed() {
        return ArithUtils.round(ArithUtils.mul(used / total, 100), 2);
    }

    public double getWait() {
        return ArithUtils.round(ArithUtils.mul(wait / total, 100), 2);
    }

    public double getFree() {
        return ArithUtils.round(ArithUtils.mul(free / total, 100), 2);
    }

	public int getCpuNum() {
		return cpuNum;
	}

	public void setCpuNum(int cpuNum) {
		this.cpuNum = cpuNum;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public void setSys(double sys) {
		this.sys = sys;
	}

	public void setUsed(double used) {
		this.used = used;
	}

	public void setWait(double wait) {
		this.wait = wait;
	}

	public void setFree(double free) {
		this.free = free;
	}
    
    

}
