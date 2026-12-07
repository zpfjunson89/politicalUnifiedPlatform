package com.renhang.iot.common.util;

import java.util.Date;


/**
 * 公共函数
 *
 * @author zhangpenghui
 * @date 18/2/6 17:49
 * @since v1.0.0
 */
public class EchartsUtils {
	/**
	 * 获取时间线轴
	 * @param 
	 */
	public static String[] getMonthArray(){
		//当年的月数
				String[] dateArray=new String[12];
				for(int i=1;i<=12;i++){
					String dateStr="";
					if(i<10){
						dateStr="0"+i;
					}else{
						dateStr=""+i;
					}
					dateArray[i-1]=dateStr;
				}
				return dateArray;
	}

	/**
	 * 获取时间线轴
	 * @param 
	 */
	public static String[] getDateArray(){
		//当月的天数
		int smax=DateUtils.getMonthHasDays(new Date());
		String[] dateArray=new String[smax];
		for(int i=1;i<=smax;i++){
			String dateStr="";
			if(i<10){
				dateStr="0"+i;
			}else{
				dateStr=""+i;
			}
			dateArray[i-1]=dateStr;
		}
		return dateArray;
	}
	
	/**
	 * 获取时间线轴
	 * @param 
	 */
	public static String[] getHoursArray(){
		//当天的时间
		String[] dateArray=new String[24];
		for(int i=0;i<24;i++){
			String dateStr="";
			if(i<10){
				dateStr="0"+i;
			}else{
				dateStr=""+i;
			}
			dateArray[i]=dateStr;
		}
		return dateArray;
	}
	/**
	 * 获取时间线轴
	 * @param 
	 */
	public static String[] getWeekArray(){
		//当周的时间
		String[] dateArray={"周一","周二","周三","周四","周五","周六","周日"};
		return dateArray;
	}
}
