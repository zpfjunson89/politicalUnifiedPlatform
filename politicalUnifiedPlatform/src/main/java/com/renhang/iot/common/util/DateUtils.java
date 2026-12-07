/**
 * Copyright (c) 2013-Now http://jeesite.com All rights reserved.
 */
package com.renhang.iot.common.util;

import java.lang.management.ManagementFactory;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.FastDateFormat;

import com.renhang.iot.project.entity.param.QueryParam;

/**
 * 日期工具类, 继承org.apache.commons.lang.time.DateUtils类
 * @author ThinkGem
 * @version 2017-1-4
 */
public class DateUtils extends org.apache.commons.lang3.time.DateUtils {
	 public static String YYYY = "yyyy";

	 public static String YYYY_MM = "yyyy-MM";

	 public static String YYYY_MM_DD = "yyyy-MM-dd";

	 public static String YYYYMMDDHHMMSS = "yyyyMMddHHmmss";

	 public static String YYYY_MM_DD_HH_MM_SS = "yyyy-MM-dd HH:mm:ss";
	private static String[] parsePatterns = {
		"yyyy-MM-dd", "yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd HH:mm", "yyyy-MM-dd HH", "yyyy-MM",
		"yyyy/MM/dd", "yyyy/MM/dd HH:mm:ss", "yyyy/MM/dd HH:mm", "yyyy/MM/dd HH", "yyyy/MM",
		"yyyy.MM.dd", "yyyy.MM.dd HH:mm:ss", "yyyy.MM.dd HH:mm", "yyyy.MM.dd HH", "yyyy.MM", 
		"yyyy年MM月dd日", "yyyy年MM月dd日 HH时mm分ss秒", "yyyy年MM月dd日 HH时mm分", "yyyy年MM月dd日 HH时", "yyyy年MM月",
		"yyyy"};
	
	/**
	 * 得到日期字符串 ，转换格式（yyyy-MM-dd）
	 */
	public static String formatDate(Date date) {
		return formatDate(date, "yyyy-MM-dd");
	}
	
	/**
	 * 得到日期字符串 默认格式（yyyy-MM-dd） pattern可以为："yyyy-MM-dd" "HH:mm:ss" "E"
	 */
	public static String formatDate(long dateTime, String pattern) {
		return formatDate(new Date(dateTime), pattern);
	}
	
	/**
	 * 得到日期字符串 默认格式（yyyy-MM-dd） pattern可以为："yyyy-MM-dd" "HH:mm:ss" "E"
	 */
	public static String formatDate(Date date, String pattern) {
		String formatDate = null;
		if (date != null){
//			if (StringUtils.isNotBlank(pattern)) {
//				formatDate = DateFormatUtils.format(date, pattern);
//			} else {
//				formatDate = DateFormatUtils.format(date, "yyyy-MM-dd");
//			}
			if (StringUtils.isBlank(pattern)) {
				pattern = "yyyy-MM-dd";
			}
			formatDate = FastDateFormat.getInstance(pattern).format(date);
		}
		return formatDate;
	}
	
	/**
	 * 得到日期时间字符串，转换格式（yyyy-MM-dd HH:mm:ss）
	 */
	public static String formatDateTime(Date date) {
		return formatDate(date, "yyyy-MM-dd HH:mm:ss");
	}
    
	/**
	 * 转成long
	 */
	public static long getLongTime(String dateStr) {
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		try {
		    Date d = df.parse(dateStr);
		    return d.getTime()/1000;
		} catch (ParseException pe) {

		}
		return 0;
	}
	/**
	 * 得到当前日期字符串 格式（yyyy-MM-dd）
	 */
	public static String getDate() {
		return getDate("yyyy-MM-dd");
	}
	
	/**
	 * 得到当前日期字符串 格式（yyyy-MM-dd） pattern可以为："yyyy-MM-dd" "HH:mm:ss" "E"
	 */
	public static String getDate(String pattern) {
//		return DateFormatUtils.format(new Date(), pattern);
		return FastDateFormat.getInstance(pattern).format(new Date());
	}
	
	/**
	 * 得到当前日期前后多少天，月，年的日期字符串
	 * @param pattern 格式（yyyy-MM-dd） pattern可以为："yyyy-MM-dd" "HH:mm:ss" "E"
	 * @param amont 数量，前为负数，后为正数
	 * @param type 类型，可参考Calendar的常量(如：Calendar.HOUR、Calendar.MINUTE、Calendar.SECOND)
	 * @return
	 */
	public static String getDate(String pattern, int amont, int type) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		calendar.add(type, amont);
		//return DateFormatUtils.format(calendar.getTime(), pattern);
		return FastDateFormat.getInstance(pattern).format(calendar.getTime());
	}
	public static String getDate(Date date,String pattern, int amont, int type) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.add(type, amont);
		return FastDateFormat.getInstance(pattern).format(calendar.getTime());
	}
	
	/**
	 * 得到当前时间字符串 格式（HH:mm:ss）
	 */
	public static String getTime() {
		return formatDate(new Date(), "HH:mm:ss");
	}

	/**
	 * 得到当前日期和时间字符串 格式（yyyy-MM-dd HH:mm:ss）
	 */
	public static String getDateTime() {
		return formatDate(new Date(), "yyyy-MM-dd HH:mm:ss");
	}

	/**
	 * 得到当前年份字符串 格式（yyyy）
	 */
	public static String getYear() {
		return formatDate(new Date(), "yyyy");
	}

	/**
	 * 得到当前月份字符串 格式（MM）
	 */
	public static String getMonth() {
		return formatDate(new Date(), "MM");
	}

	/**
	 * 得到当天字符串 格式（dd）
	 */
	public static String getDay() {
		return formatDate(new Date(), "dd");
	}

	/**
	 * 得到当前星期字符串 格式（E）星期几
	 */
	public static String getWeek() {
		return formatDate(new Date(), "E");
	}
	
	/**
	 * 日期型字符串转化为日期 格式   see to DateUtils#parsePatterns
	 */
	public static Date parseDate(Object str) {
		if (str == null){
			return null;
		}
		try {
			return parseDate(str.toString(), parsePatterns);
		} catch (ParseException e) {
			return null;
		}
	}
	public static final String parseDateToStr(final String format, final Date date) {
        return new SimpleDateFormat(format).format(date);
    }
	/**
     * 获取当前Date型日期
     *
     * @return Date() 当前日期
     */
    public static Date getNowDate() {
        return new Date();
    }
	/**
     * 计算两个时间差
     */
    public static String getDatePoor(Date endDate, Date nowDate) {
        long nd = 1000 * 24 * 60 * 60;
        long nh = 1000 * 60 * 60;
        long nm = 1000 * 60;
        // long ns = 1000;
        // 获得两个时间的毫秒时间差异
        long diff = endDate.getTime() - nowDate.getTime();
        // 计算差多少天
        long day = diff / nd;
        // 计算差多少小时
        long hour = diff % nd / nh;
        // 计算差多少分钟
        long min = diff % nd % nh / nm;
        // 计算差多少秒//输出结果
        // long sec = diff % nd % nh % nm / ns;
        return day + "天" + hour + "小时" + min + "分钟";
    }
	/**
	 * 获取过去的天数
	 * @param date
	 * @return
	 */
	public static long pastDays(Date date) {
		long t = System.currentTimeMillis()-date.getTime();
		return t/(24*60*60*1000);
	}

	/**
	 * 获取过去的小时
	 * @param date
	 * @return
	 */
	public static long pastHour(Date date) {
		long t = System.currentTimeMillis()-date.getTime();
		return t/(60*60*1000);
	}
	
	/**
	 * 获取过去的分钟
	 * @param date
	 * @return
	 */
	public static long pastMinutes(Date date) {
		long t = System.currentTimeMillis()-date.getTime();
		return t/(60*1000);
	}
    
	/**
	 * 获取两个日期之间的天数
	 * 
	 * @param before
	 * @param after
	 * @return
	 */
	public static double getDistanceOfTwoDate(Date before, Date after) {
		long beforeTime = before.getTime();
		long afterTime = after.getTime();
		return (afterTime - beforeTime) / (1000 * 60 * 60 * 24);
	}
	
	/**
	 * 获取某月有几天
	 * @param date 日期
	 * @return 天数
	 */
	public static int getMonthHasDays(Date date){
//		String yyyyMM = new SimpleDateFormat("yyyyMM").format(date);
		String yyyyMM = FastDateFormat.getInstance("yyyyMM").format(date);
		String year = yyyyMM.substring(0, 4);
		String month = yyyyMM.substring(4, 6);
		String day31 = ",01,03,05,07,08,10,12,";
		String day30 = "04,06,09,11";
		int day = 0;
		if (day31.contains(month)) {
			day = 31;
		} else if (day30.contains(month)) {
			day = 30;
		} else {
			int y = Integer.parseInt(year);
			if ((y % 4 == 0 && (y % 100 != 0)) || y % 400 == 0) {
				day = 29;
			} else {
				day = 28;
			}
		}
		return day;
	}
	
	/**
	 * 获取日期是当年的第几周
	 * @param date
	 * @return
	 */
	public static int getWeekOfYear(Date date){
		Calendar cal = Calendar.getInstance(); 
		cal.setTime(date);
		return cal.get(Calendar.WEEK_OF_YEAR);
	}
	
	public static String getDateStrByWeekInt(int t){
		Calendar calendar  = Calendar.getInstance();
		calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
		calendar.add(Calendar.DATE, t);
		Date day = calendar.getTime();
		return formatDate(day);
	}
	/**
	 * 获取日期是当年的上周是第几周
	 * @param date
	 * @return
	 */
	public static Date getLastWeek(){
		Date currentDate = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(currentDate);
        calendar.add(Calendar.WEEK_OF_YEAR, -1);
        calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
       return calendar.getTime();
	}
	/**
	 * 获取日期是上个月日期
	 * @param date
	 * @return
	 */
	public static String  getLastMonth(){
		 // 创建 Calendar 对象并设置为当前时间
	    Calendar calendar = Calendar.getInstance();
	    // 将日期调整到上一个月份
	    calendar.add(Calendar.MONTH, -1);
	    String dateStr=formatDate(calendar.getTime());
	    return dateStr;
	}
	/**
	 * 获取日期是上个年日期
	 * @param date
	 * @return
	 */
	public static String  getLastYear(){
		 // 创建 Calendar 对象并设置为当前时间
	    Calendar calendar = Calendar.getInstance();
	    // 将日期调整到上一个月份
	    calendar.add(Calendar.YEAR, -1);
	    String dateStr=formatDate(calendar.getTime());
	    return dateStr;
	}
    
    

	/**
	 * 获取一天的开始时间（如：2015-11-3 00:00:00.000）
	 * @param date 日期
	 * @return
	 */
	public static Date getOfDayFirst(Date date) {
		if (date == null){
			return null;
		}
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.set(Calendar.HOUR, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		return calendar.getTime();
	}
	
	/**
	 * 获取一天的最后时间（如：2015-11-3 23:59:59.999）
	 * @param date 日期
	 * @return
	 */
	public static Date getOfDayLast(Date date) {
		if (date == null){
			return null;
		}
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.set(Calendar.HOUR, 23);
		calendar.set(Calendar.MINUTE, 59);
		calendar.set(Calendar.SECOND, 59);
		return calendar.getTime();
	}
	
	/**
	 * 获取服务器启动时间
	 * @param date
	 * @return
	 */
	public static Date getServerStartDate(){
		long time = ManagementFactory.getRuntimeMXBean().getStartTime();
		return new Date(time);
	}
	
	/**
	 * 格式化为日期范围字符串
	 * @param beginDate 2018-01-01
	 * @param endDate 2018-01-31
	 * @return 2018-01-01 ~ 2018-01-31
	 * @author ThinkGem
	 */
	public static String formatDateBetweenString(Date beginDate, Date endDate){
		String begin = DateUtils.formatDate(beginDate);
		String end = DateUtils.formatDate(endDate);
		if (StringUtils.isNotBlank(begin)&&StringUtils.isNotBlank( end)){
			return begin + " ~ " + end;
		}
		return null;
	}
	
	/**
	 * 解析日期范围字符串为日期对象
	 * @param dateString 2018-01-01 ~ 2018-01-31
	 * @return new Date[]{2018-01-01, 2018-01-31}
	 * @author ThinkGem
	 */
	public static Date[] parseDateBetweenString(String dateString){
		Date beginDate = null; Date endDate = null;
		if (StringUtils.isNotBlank(dateString)){
			String[] ss = StringUtils.split(dateString, "~");
			if (ss != null && ss.length == 2){
				String begin = StringUtils.trim(ss[0]);
				String end = StringUtils.trim(ss[1]);
				if (StringUtils.isNotBlank(begin)&&StringUtils.isNotBlank( end)){
					beginDate = DateUtils.parseDate(begin);
					endDate = DateUtils.parseDate(end);
				}
			}
		}
		return new Date[]{beginDate, endDate};
	}
	/**
	 * 获取当前时间到凌晨12点的秒数
	 * @return
	 */
	public static Long getSecondsNextEarlyMorning() {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DAY_OF_YEAR, 1);
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.MILLISECOND, 0);
		return (cal.getTimeInMillis() - System.currentTimeMillis()) / 1000;
	}
	/**
	 * 获取当前时间到凌晨12点的秒数
	 * @return
	 */
	public static Long getSecondsNextEarlyMorning(Date curDate) {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DAY_OF_YEAR, 1);
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.MILLISECOND, 0);
		return (cal.getTimeInMillis() - curDate.getTime()) / 1000;
	}
	/**
	 * 获取当前时间是本日、本月、本年的排行第几
	 * @return
	 */
	public static int getIntOfWeekMonthYear(String type) {
        Calendar calendar = Calendar.getInstance();
        Date today = new Date();
        calendar.setTime(today);// 此处可换为具体某一时间
        int dayInt=0;
        if("month".equals(type)){
        	  dayInt = calendar.get(Calendar.DAY_OF_MONTH);
        }else if("year".equals(type)){
        	 dayInt = calendar.get(Calendar.MONTH)+1;
        }else if("day".equals(type)){
       	 	dayInt = calendar.get(Calendar.HOUR_OF_DAY);
        }else if("week".equals(type)){
        	Date startDate=getStartTimeOfCurrentWeek(today);
        	double  d=getDistanceOfTwoDate(startDate,today);
        	dayInt=new BigDecimal(d).setScale(0,RoundingMode.HALF_DOWN).intValue()+1;
        }
       return dayInt;   
	}
	
	
	
	 /**
     * 获取指定天的开始时间
     * @return
     */
    public static Date getStartTimeOfCurrentDay(Date date){
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.setTime(date);
        setMinTimeOfDay(calendar);
        return calendar.getTime();
    }

    /**
     * 获取指定天的结束时间
     * @return
     */
    public static Date getEndTimeOfCurrentDay(Date date){
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.setTime(date);
        setRealTimeOfDay(calendar);
        return calendar.getTime();
    }

    /**
     * 获取指定周的开始时间
     * @return
     */
    public static Date getStartTimeOfCurrentWeek(Date date){
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.setTime(date);
        calendar.setFirstDayOfWeek(Calendar.MONDAY);
        calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        setMinTimeOfDay(calendar);
        return calendar.getTime();
    }

    /**
     * 获取指定周的结束时间
     * @return
     */
    public static Date getEndTimeOfCurrentWeek(Date date){
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.setTime(date);
        calendar.setFirstDayOfWeek(Calendar.MONDAY);
        calendar.set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY);
        setRealTimeOfDay(calendar);
        return calendar.getTime();
    }

    /**
     * 获取指定月的开始时间
     * @return
     */
    public static Date getStartTimeOfCurrentMonth(Date date){
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.setTime(date);
        calendar.set(calendar.get(Calendar.YEAR),calendar.get(Calendar.MONTH),1);
        setMinTimeOfDay(calendar);
        return calendar.getTime();
    }

    /**
     * 获取指定月的结束时间
     * @return
     */
    public static Date getEndTimeOfCurrentMonth(Date date){
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.setTime(date);
        int maxMonthDay = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        calendar.set(calendar.get(Calendar.YEAR),calendar.get(Calendar.MONTH),maxMonthDay);
        setRealTimeOfDay(calendar);
        return calendar.getTime();
    }

    /**
     * 获取指定年的开始时间 注意月份要减1
     * @return
     */
    public static Date getStartTimeOfCurrentYear(Date date){
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.setTime(date);
        calendar.set(calendar.get(Calendar.YEAR),0,1);
        setMinTimeOfDay(calendar);
        return calendar.getTime();
    }

    /**
     * 获取指定年的结束时间 注意月份要减1
     * @return
     */
    public static Date getEndTimeOfCurrentYear(Date date){
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.setTime(date);
        calendar.set(calendar.get(Calendar.YEAR),11,31);
        setRealTimeOfDay(calendar);
        return calendar.getTime();
    }
    
   /**
     * 设置当天的开始时间
     * @param calendar
     */
    private static void setMinTimeOfDay(Calendar calendar) {
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MINUTE, 0);
    }
    /**
     * 设置当天的实时结束时间
     * @param calendar
     */
    private static void setRealTimeOfDay(Calendar calendar) {
        calendar.set(Calendar.SECOND, 00);
    }
    /**
     * 设置当天最大结束时间
     * @param calendar
     */
    private static void setMaxTimeOfDay(Calendar calendar) {
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        
    }
    /**
	 * 获取最近一个小时时间开始和结束时间范围
	 * @return
	 */
	public static QueryParam getRecentlyHourRandeForTime() {
		 QueryParam param=new QueryParam();
		 Date today=new Date();
		 String dateStr1=getDate(today,"yyyy-MM-dd HH:mm:ss", -1, Calendar.HOUR);
		 String dateStr2=formatDate(today,"yyyy-MM-dd HH:mm:ss");
		 param.getCondition().put("beginTime", dateStr1);
   		 param.getCondition().put("endTime", dateStr2);
   		 return param;
	}
	 /**
		 * 获取最近24小时时间开始和结束时间范围
		 * @return
		 */
	public static QueryParam getRecentlyDayRandeForTime() {
		QueryParam param=new QueryParam();
		Date today=new Date();
		String dateStr1=getDate(today,"yyyy-MM-dd HH:mm:ss", -1, Calendar.DAY_OF_YEAR);
		String dateStr2=formatDate(today,"yyyy-MM-dd HH:mm:ss");
		param.getCondition().put("beginTime", dateStr1);
	   	param.getCondition().put("endTime", dateStr2);
	   	return param;
	}
		
		
		
	/**
	 * 获取当天时间开始和结束时间范围
	 * @return
	 */
	public static QueryParam getDayRandeForTime() {
		 QueryParam param=new QueryParam();
		 Date today=new Date();
		 Date date1=getStartTimeOfCurrentDay(today);
		 Date date2=getEndTimeOfCurrentDay(today);
		 String dateStr1=formatDate(date1,"yyyy-MM-dd HH:mm:ss");
		 String dateStr2=formatDate(date2,"yyyy-MM-dd HH:mm:ss");
		 param.getCondition().put("beginTime", dateStr1);
   		 param.getCondition().put("endTime", dateStr2);
   		 return param;
	}
	
	
	/**
	 * 获取当前周时间开始和结束时间范围
	 * @return
	 */
	public static QueryParam getWeekRandeForTime() {
		 QueryParam param=new QueryParam();
		 Date today=new Date();
		 Date date1=getStartTimeOfCurrentWeek(today);
		 Date date2=getEndTimeOfCurrentDay(today);
		 String dateStr1=formatDate(date1,"yyyy-MM-dd HH:mm:ss");
		 String dateStr2=formatDate(date2,"yyyy-MM-dd HH:mm:ss");
		 param.getCondition().put("beginTime", dateStr1);
   		 param.getCondition().put("endTime", dateStr2);
   		 return param;
	}
	/**
	 * 获取当前月时间开始和结束时间范围
	 * @return
	 */
	public static QueryParam getMonthRandeForTime() {
		 QueryParam param=new QueryParam();
		 Date today=new Date();
		 Date date1=getStartTimeOfCurrentMonth(today);
		 Date date2=getEndTimeOfCurrentDay(today);
		 String dateStr1=formatDate(date1,"yyyy-MM-dd HH:mm:ss");
		 String dateStr2=formatDate(date2,"yyyy-MM-dd HH:mm:ss");
		 param.getCondition().put("beginTime", dateStr1);
   		 param.getCondition().put("endTime", dateStr2);
   		 return param;
	}
	/**
	 * 获取当前年时间开始和结束时间范围
	 * @return
	 */
	public static QueryParam getYearRandeForTime() {
		 QueryParam param=new QueryParam();
		 Date today=new Date();
		 Date date1=getStartTimeOfCurrentYear(today);
		 Date date2=getEndTimeOfCurrentDay(today);
		 String dateStr1=formatDate(date1,"yyyy-MM-dd HH:mm:ss");
		 String dateStr2=formatDate(date2,"yyyy-MM-dd HH:mm:ss");
		 param.getCondition().put("beginTime", dateStr1);
   		 param.getCondition().put("endTime", dateStr2);
   		 return param;
	}
	

	
	/**
	 * 获取当上一分钟时间开始和结束时间范围
	 * @return
	 */
	public static QueryParam getMintueRandeForTime() {
		 QueryParam param=new QueryParam();
   		 Calendar aCalendar = Calendar.getInstance(Locale.CHINA);
   		 aCalendar.add(Calendar.MINUTE, -1);
   		 int year = aCalendar.get(Calendar.YEAR);//年
   		 int month = aCalendar.get(Calendar.MONTH)+1;//月
   		 int day = aCalendar.get(Calendar.DATE);//日
   		 int hour = aCalendar.get(Calendar.HOUR_OF_DAY);//时
   		 int minute = aCalendar.get(Calendar.MINUTE);//分
   		 String monthStr =month<10?"0"+month:""+month;
   		 String dayStr=day<10?"0"+day:""+day;
   		 String hourStr=hour<10?"0"+hour:""+hour;
   		 String minuteStr=minute<10?"0"+minute:""+minute;
   		 String dateStr = year+"-"+monthStr+"-"+dayStr;
   		 param.getCondition().put("beginTime", dateStr+" "+hourStr+":"+minuteStr+":00");
   		 param.getCondition().put("endTime", dateStr+" "+hourStr+":"+minuteStr+":59");
   		 return param;
	}
	
	/**
	 * 获取多少分钟之前的时间
	 * @return
	 */
	public static QueryParam getMintueTimeByCount(int count) {
		 QueryParam param=new QueryParam();
		 Calendar now = Calendar.getInstance();
		 String nowStr=formatDate(now.getTime(),"yyyy-MM-dd HH:mm:ss");
	     System.out.println("当前时间为：" +nowStr);
	     now.add(Calendar.MINUTE, -10);
	     String beforeStr=formatDate(now.getTime(),"yyyy-MM-dd HH:mm:ss");
	     System.out.println("10分钟之前的时间为：" + beforeStr);
   		 param.getCondition().put("beginTime", nowStr);
   		 param.getCondition().put("endTime", beforeStr);
   		 return param;
	}
	
	
	
	/**
	 * 获取当今年开始以及今年结束（昨日结束）最大范围
	 * @return
	 */
	public static QueryParam getYearAndMaxRandeForTime(String dateStr) {
		 QueryParam param=new QueryParam();		 
		 Date today=parseDate(dateStr);
		 Date date1=getStartTimeOfCurrentYear(today);
		 String dateStr1=formatDate(date1,"yyyy-MM-dd HH:mm:ss");
		 param.getCondition().put("beginTime", dateStr1);
   		 param.getCondition().put("endTime", dateStr+" 23:59:59" );
   		 return param;
	}
	
	/**
	 * 获取前一天时间开始和结束时间范围
	 * @return
	 */
	public static QueryParam getLastDayRandeForTime() {
		 QueryParam param=new QueryParam();
		 Calendar cal = Calendar.getInstance();
		 cal.add(Calendar.DATE, -1);
		 setMinTimeOfDay(cal);
		 String dateStr1=formatDate(cal.getTime(),"yyyy-MM-dd HH:mm:ss");
		 setMaxTimeOfDay(cal);
		 String dateStr2=formatDate(cal.getTime(),"yyyy-MM-dd HH:mm:ss");
		 param.getCondition().put("beginTime", dateStr1);
   		 param.getCondition().put("endTime", dateStr2);
   		 return param;
	}
	
	
	public static Date calculateExpectTime(Integer cycleValue,String cycleType) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        if (cycleType != null) {
            switch (cycleType) {
                case "DAY":
                    calendar.add(Calendar.DAY_OF_MONTH, cycleValue != null ? cycleValue : 1);
                    break;
                case "WEEK":
                    calendar.add(Calendar.WEEK_OF_YEAR, cycleValue != null ? cycleValue : 1);
                    break;
                case "MONTH":
                    calendar.add(Calendar.MONTH, cycleValue != null ? cycleValue : 1);
                    break;
                case "YEAR":
                    calendar.add(Calendar.YEAR, cycleValue != null ? cycleValue : 1);
                    break;
                default:
                    break;
            }
        }
        // 设置期望时间为当天17:00
        calendar.set(Calendar.HOUR_OF_DAY, 17);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        
        return calendar.getTime();
    }
	
	public static void main(String[] args) {
		 try {
			 QueryParam str=DateUtils.getLastDayRandeForTime();
			 System.out.println(str);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
    }
    
	
}
