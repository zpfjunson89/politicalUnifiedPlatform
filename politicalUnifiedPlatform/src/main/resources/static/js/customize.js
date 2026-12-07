
/**
 *
 * @param 获取当前时间
 */
function getTimeFull(){
	 var vWeek, vWeek_s, vDay;
     vWeek = ["星期天", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六"];
     var date = new Date();
     year = date.getFullYear();
     month = date.getMonth() + 1;
     day = date.getDate();
     hours = date.getHours();
     minutes = date.getMinutes();
     seconds = date.getSeconds();
     vWeek_s = date.getDay();
     var timeFull = year + "-" + month + "-" + day + " " + hours + ":" + minutes +
         ":" + seconds + " " + vWeek[vWeek_s];
    return timeFull;
}
/**
*
* @param 获取当前时间
*/
function getTimeDateFull(){
	 var  vDay;
    var date = new Date();
    year = date.getFullYear();
    month = date.getMonth() + 1;
    day = date.getDate();
   
    var timeFull = year + "-" + month + "-" + day;
   return timeFull;
}