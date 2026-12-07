package com.renhang.iot.common.util;
import com.renhang.iot.project.entity.iot.MAreaBasicInfo;
import com.renhang.iot.project.entity.system.SMenuInfo;

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 公共函数
 *
 * @author zhangpenghui
 * @date 18/2/6 17:49
 * @since v1.0.0
 */
public class CommonUtils {
    private static final String[] DIGITS = new String[]{"零", "壹", "贰", "叁", "肆", "伍", "陆", "柒", "捌", "玖"};
    private static final String[] RADICES = new String[]{"", "拾", "佰", "仟"};
    private static final String[] BIG_RADICES = new String[]{"", "万", "亿"};
    private static final String[] DECIMALS = new String[]{"角", "分"};
    private static final String INTER = "整";
    private static final String CN_DOLLAR = "元";
    private static final String DOT = "\\.";
    private static final String DOUBLE_ZERO = "00";
    private static final String ZERO = "0";



    /**
     * 金额大写转换
     *
     * @param amount
     * @return
     */
    public static String amountToUppercase(double amount) {
        try {
            // 保存最终结果
            StringBuilder res = new StringBuilder();
            DecimalFormat decimalFormat = new DecimalFormat("#.00");
            String amountStr = decimalFormat.format(amount);
            String[] parts = amountStr.split(DOT);
            String integral = parts[0];
            String decimal = parts[1];

            // 处理整数部分
            int zeroCount = 0;
            for (int i = 0; i < integral.length(); i++) {
                int p = integral.length() - i - 1;
                String d = integral.substring(i, i + 1);
                int quotient = p / 4;
                int modulus = p % 4;
                if (ZERO.equals(d)) {
                    zeroCount++;
                } else {
                    if (zeroCount > 0) {
                        res.append(DIGITS[0]);
                    }
                    zeroCount = 0;
                    res.append(DIGITS[Integer.valueOf(d)]).append(RADICES[modulus]);
                }
                if (modulus == 0 && zeroCount < 4) {
                    res.append(BIG_RADICES[quotient]);
                }
            }
            res.append(CN_DOLLAR);
            // 处理小数部分
            if (!DOUBLE_ZERO.equals(decimal)) {
                for (int i = 0; i < decimal.length(); i++) {
                    String num = decimal.substring(i, i + 1);
                    int idx = Integer.valueOf(num);
                    if (Integer.valueOf(num) > 0) {
                        res.append(DIGITS[idx]).append(DECIMALS[i]);
                    } else {
                        if (i < decimal.length() - 1) {
                            res.append(DIGITS[idx]).append(DECIMALS[i]);
                        }
                    }
                }
            } else {
                res.append(INTER);
            }

            return res.toString();
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * 列表转换成树结构
     *
     * @param areaInfoList
     * @return
     */
    public static List<MAreaBasicInfo> createTree(List<MAreaBasicInfo> areaInfoList) {

        List<MAreaBasicInfo> trees = new ArrayList<>();
        for (MAreaBasicInfo areaInfo : areaInfoList) {
            if (areaInfo.getPid() == null||"".equals(areaInfo.getPid())) {
                trees.add(areaInfo);
            }
            for (MAreaBasicInfo it : areaInfoList) {
                if (areaInfo.getId().equals(it.getPid())) {
                    if (areaInfo.getChildren() == null) {
                    	areaInfo.setChildren(new ArrayList<>());
                    }
                    areaInfo.getChildren().add(it);
                }
            }
        }
        return trees;
    }

    /**
     * 菜单列表转换树
     *
     * @param menus
     * @return
     */
    public static List<SMenuInfo> createMenuTree(List<SMenuInfo> menus) {

        List<SMenuInfo> trees = new ArrayList<>();
        for (SMenuInfo menu : menus) {
            // 根菜单
            if (menu.getPid() == null) {
                trees.add(menu);
            }

            for (SMenuInfo it : menus) {
                if (menu.getId()==it.getPid()) {
                    if (menu.getChildren() == null) {
                        menu.setChildren(new ArrayList<>());
                    }

                    menu.getChildren().add(it);
                }
            }
        }
        return trees;
    }


    /**
     * 将字符串渲染到客户端
     * 
     * @param response
     *            渲染对象
     * @param string
     *            待渲染的字符串
     * @return null
     */
    public static String renderString(HttpServletResponse response,
	    String string) {
	return renderString(response, string, null);
    }

    /**
     * 将字符串渲染到客户端
     * 
     * @param response
     *            渲染对象
     * @param string
     *            待渲染的字符串
     * @return null
     */
    public static String renderString(HttpServletResponse response,
	    String string, String type) {
	try {
	    // response.reset(); // 先注释掉，否则以前设置的Header会被清理掉，如ajax登录设置记住我Cookie
	    response.setContentType(type == null ? "application/json" : type);
	    response.setCharacterEncoding("utf-8");
	    response.getWriter().print(string);
	} catch (IOException e) {
	    e.printStackTrace();
	}
		return null;
    }
    
    
 
 
}
