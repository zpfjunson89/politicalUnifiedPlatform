package com.renhang.iot.common.util;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.imageio.ImageIO;
import javax.swing.filechooser.FileSystemView;

import com.alibaba.fastjson.JSONObject;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

public class QRCodeUtil {

    /**
     * CODE_WIDTH：二维码宽度，单位像素
     * CODE_HEIGHT：二维码高度，单位像素
     * FRONT_COLOR：二维码前景色，0x000000 表示黑色
     * BACKGROUND_COLOR：二维码背景色，0xFFFFFF 表示白色
     * 演示用 16 进制表示，和前端页面 CSS 的取色是一样的，注意前后景颜色应该对比明显，如常见的黑白
     */
	private static final int CODE_WIDTH = 360;
    private static final int CODE_HEIGHT = 360;
    //前景色  黑色
    private static final int FRONT_COLOR = 0x000000;
    //背景色 白色
    private static final int BACKGROUND_COLOR = 0xFFFFFF;


    /**
     * @param codeContent        二维码参数内容，如果是一个网页地址，如 https://www.baidu.com/ 则 微信扫一扫会直接进入此地址， 如果是一些参数，如
     *                           1541656080837，则微信扫一扫会直接回显这些参数值
     * @param codeImgFileSaveDir 二维码图片保存的目录,如 D:/codes
     * @param fileName           二维码图片文件名称，带格式,如 123.png
     */
    public static void createCodeToFile(String codeContent, String savePath, String fileName) {
        try {
            if (codeContent == null || "".equals(codeContent)) {
                //二维码内容为空，不进行操作...
                return;
            }
            codeContent = codeContent.trim();
            File codeImgFileSaveDir = new File(savePath);
            if(!codeImgFileSaveDir.exists()&&!codeImgFileSaveDir.isDirectory()){
            	codeImgFileSaveDir = null ;
             }
            if (codeImgFileSaveDir == null || codeImgFileSaveDir.isFile()) {
            	//二维码图片存在目录为空，默认放在桌面...
                codeImgFileSaveDir = FileSystemView.getFileSystemView().getHomeDirectory();
            }
            if (!codeImgFileSaveDir.exists()) {
            	//二维码图片存在目录不存在，开始创建...
                codeImgFileSaveDir.mkdirs();
            }
            if (fileName == null || "".equals(fileName)) {
            	//二维码图片文件名为空，随机生成 png 格式图片...
                fileName = new Date().getTime() + ".png";
            }

            // 生成二维码位矩阵
            BitMatrix bitMatrix = generateBitMatrix(codeContent);
            
            // 将位矩阵转换为BufferedImage
            BufferedImage bufferedImage = convertToBufferedImage(bitMatrix);
 
            // 保存到文件
            File codeImgFile = new File(codeImgFileSaveDir, fileName);
            ImageIO.write(bufferedImage, "png", codeImgFile);

            System.out.println("二维码图片生成成功：" + codeImgFile.getPath());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * 生成二维码并返回Base64字符串
     * @param codeContent 二维码内容
     * @return Base64编码的图片字符串（PNG格式）
     */
    public static String createCodeToBase64(String codeContent) {
        try {
            if (codeContent == null || "".equals(codeContent)) {
                return null;
            }
            codeContent = codeContent.trim();
            
            // 生成二维码位矩阵
            BitMatrix bitMatrix = generateBitMatrix(codeContent);
            
            // 将位矩阵转换为BufferedImage
            BufferedImage bufferedImage = convertToBufferedImage(bitMatrix);
            
            // 将BufferedImage转换为字节数组
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(bufferedImage, "png", baos);
            byte[] imageBytes = baos.toByteArray();
            
            // 将字节数组转换为Base64字符串
            String base64String = Base64.getEncoder().encodeToString(imageBytes);
            
            // 添加Base64前缀，可以直接在HTML的img标签中使用
            String base64Image = "data:image/png;base64," + base64String;
            
            return base64Image;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 生成二维码位矩阵
     * @param codeContent 二维码内容
     * @return BitMatrix对象
     */
    private static BitMatrix generateBitMatrix(String codeContent) throws Exception {
        Map<EncodeHintType, Object> hints = new HashMap<EncodeHintType, Object>();
        hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);
        hints.put(EncodeHintType.MARGIN, 1);
        
        MultiFormatWriter multiFormatWriter = new MultiFormatWriter();
        return multiFormatWriter.encode(codeContent, BarcodeFormat.QR_CODE, CODE_WIDTH, CODE_HEIGHT, hints);
    }
    
    /**
     * 将BitMatrix转换为BufferedImage
     * @param bitMatrix 二维码位矩阵
     * @return BufferedImage对象
     */
    private static BufferedImage convertToBufferedImage(BitMatrix bitMatrix) {
        BufferedImage bufferedImage = new BufferedImage(CODE_WIDTH, CODE_HEIGHT, BufferedImage.TYPE_INT_BGR);
        for (int x = 0; x < CODE_WIDTH; x++) {
            for (int y = 0; y < CODE_HEIGHT; y++) {
                bufferedImage.setRGB(x, y, bitMatrix.get(x, y) ? FRONT_COLOR : BACKGROUND_COLOR);
            }
        }
        return bufferedImage;
    }

    public static void main(String[] args) {
        // 测试文件生成
    	JSONObject obj=new JSONObject();
    	obj.put("deviceId", "2059164001706749958");
    	String objString=JsonEnhancer.toJson(obj);
        //QRCodeUtil.createCodeToFile("http://localhost:9092/applet/activity/showQcodeActivityInfo", "", "test_qr.png");
    	QRCodeUtil.createCodeToFile(objString, "", "test_qr.png");
        
    	
    	
        // 测试Base64生成
//        String base64QRCode = createCodeToBase64("http://localhost:9092/applet/activity/showQcodeActivityInfo");
//        if (base64QRCode != null) {
//            System.out.println("二维码Base64生成成功！");
//            // 可以截取前100个字符预览
//            System.out.println("Base64预览（前100字符）：" + base64QRCode.substring(0, Math.min(100, base64QRCode.length())) + "...");
//            System.out.println("Base64总长度：" + base64QRCode.length());
//        }
    }
}