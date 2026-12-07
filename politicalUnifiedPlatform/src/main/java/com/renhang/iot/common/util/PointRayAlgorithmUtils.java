package com.renhang.iot.common.util;

/**
 * 实现射线交叉法
 *
 * @author zhangpenghui
 * @date 25/3/6 17:49
 * @since v1.0.0
 */
public class PointRayAlgorithmUtils {
	/**
     * 判断点是否在多边形内部或边界上
     *
     * @param point   待测点，格式为 {x, y}
     * @param polygon 多边形顶点列表，格式为 {{x1, y1}, {x2, y2}, ...}
     * @return 0（点在多边形外部），1（点在多边形边界上），2（点在多边形内部）
     */
    public static int isPointInPolygon(double[] point, double[][] polygon) {
        double x = point[0];
        double y = point[1];
        int n = polygon.length;
        boolean inside = false;
        // 遍历多边形的每一条边
        for (int i = 0; i < n; i++) {
            double x1 = polygon[i][0];
            double y1 = polygon[i][1];
            double x2 = polygon[(i + 1) % n][0]; // 下一个顶点，循环到第一个顶点
            double y2 = polygon[(i + 1) % n][1];
            // 检查点是否在边的 y 范围内
            if (Math.min(y1, y2) < y && y <= Math.max(y1, y2)) {
                // 计算射线与边的交点的 x 坐标
                double xIntersect = (y - y1) * (x2 - x1) / (y2 - y1) + x1;
                // 如果点在边上，直接返回边界
                if (isPointOnSegment(x1, y1, x2, y2, x, y)) {
                    return 1; // 点在边界上
                }
                // 如果交点在点的右侧，则交叉次数加 1
                if (x < xIntersect) {
                    inside = !inside;
                }
            }
        }
        return inside ? 2 : 0; // 2 表示内部，0 表示外部
    }

    /**
     * 判断点是否在线段上
     *
     * @param x1 线段起点 x 坐标
     * @param y1 线段起点 y 坐标
     * @param x2 线段终点 x 坐标
     * @param y2 线段终点 y 坐标
     * @param x  待测点 x 坐标
     * @param y  待测点 y 坐标
     * @return true（点在线段上）或 false（点不在线段上）
     */
    private static boolean isPointOnSegment(double x1, double y1, double x2, double y2, double x, double y) {
        // 检查点是否在线段的矩形范围内
        if (x < Math.min(x1, x2) || x > Math.max(x1, x2) || y < Math.min(y1, y2) || y > Math.max(y1, y2)) {
            return false;
        }
        // 检查点是否在线段的直线上
        double crossProduct = (x - x1) * (y2 - y1) - (y - y1) * (x2 - x1);
        if (Math.abs(crossProduct) > 1e-12) {
            return false;
        }
        return true;
    }
    /**
     * 转数组
     *
     */
    public static double[][] changePointArray(String[] pointArr) {
    	int len=pointArr.length;
    	double[][] array = new double[len][2];
    	 // 区域相关点位数组：x1,y1##x2,y2##x3,y3##x4,y4##x5,y5
        for (int i = 0; i < len; i++) {
        	//x1,y1
        	String pointStr=pointArr[i];
        	String pointX=pointStr.split(",")[0];
        	String pointY=pointStr.split(",")[1];
        	double pointXDouble=Double.parseDouble(pointX);
        	double pointYDouble=Double.parseDouble(pointY);
        	array[i][0] = pointXDouble;
        	array[i][1] = pointYDouble;
        }
        return array;
    }

    public static void main(String[] args) {
        // 定义一个不规则多边形
        double[][] polygon = {
            {1, 1}, {5, 1}, {5, 5}, {3, 7}, {1, 5}
        };
        // 测试点
        double[] point1 = {3, 3}; // 在多边形内部
        double[] point2 = {6, 6}; // 在多边形外部
        double[] point3 = {5, 5}; // 在多边形边界上
        // 判断点是否在多边形内部、边界上或外部
        System.out.println(isPointInPolygon(point1, polygon)); // 输出: 2（内部）
        System.out.println(isPointInPolygon(point2, polygon)); // 输出: 0（外部）
        System.out.println(isPointInPolygon(point3, polygon)); // 输出: 1（边界上）
    }
}
