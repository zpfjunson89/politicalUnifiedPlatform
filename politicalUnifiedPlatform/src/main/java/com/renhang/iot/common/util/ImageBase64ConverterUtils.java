package com.renhang.iot.common.util;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Base64;

import net.coobird.thumbnailator.Thumbnails;

import org.springframework.web.multipart.MultipartFile;

/**
 * @author zhangpenghui
 * @date 2021/7/22 16:13
 * @since v1.0.0
 */
public class ImageBase64ConverterUtils {
	/**
     * base64编码字符串转换为图片
     * @param imgStr base64编码字符串
     * @param path 图片路径
     * @return
     */
    public static void base64StrToImage(String fileBase64String, String filePath, String fileName) {
        Base64.Decoder decoder = Base64.getDecoder();
        try {
            // 解密
            byte[] b = decoder.decode(fileBase64String);
            // 处理数据
            for (int i = 0; i < b.length; ++i) {
                if (b[i] < 0) {
                    b[i] += 256;
                }
            }
            //文件夹不存在则自动创建
            File tempFile = new File(filePath+fileName);
            if (!tempFile.getParentFile().exists()) {
                tempFile.getParentFile().mkdirs();
            }
            OutputStream out = new FileOutputStream(tempFile);
            out.write(b);
            out.flush();
            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	/**
     * 传递转换成Base64字符串
    *
    * @param imgPath     
    */
   public static String convertFileToBase64(MultipartFile file) {
       byte[] data = null;
		try {
			data = file.getBytes();
		} catch (IOException e) {
			e.printStackTrace();
		}
       // 对字节数组进行Base64编码，得到Base64编码的字符串
       Base64.Encoder encoder = Base64.getEncoder();
       String base64Str = encoder.encodeToString(data);
       return base64Str;
   }
   /**
    * 本地文件（图片、excel等）转换成Base64字符串
   *
   * @param imgPath     
   */
   public static String convertLocalFileToBase64(String imgPath) {
       byte[] data = null;
       // 读取图片字节数组
       File file = new File(imgPath);
       if(!file.exists()){
        return "";
       }
       try {
           InputStream in = new FileInputStream(imgPath);
           data = new byte[in.available()];
           in.read(data);
           in.close();
       } catch (IOException e) {
           e.printStackTrace();
       }
       Base64.Encoder encoder = Base64.getEncoder();
	   String base64Str = encoder.encodeToString(data);
       return base64Str;
   }


   /**
    * 将base64字符串，生成文件
    */
   public static File convertBase64ToFile(String fileBase64String, String filePath, String fileName) {

       BufferedOutputStream bos = null;
       FileOutputStream fos = null;
       File file = null;
       try {
           File dir = new File(filePath);
           if (!dir.exists() && dir.isDirectory()) {//判断文件目录是否存在
               dir.mkdirs();
           }
           Base64.Decoder decoder = Base64.getDecoder();
           byte[] bfile = decoder.decode(fileBase64String);
           file = new File(filePath + File.separator + fileName);
           fos = new FileOutputStream(file);
           bos = new BufferedOutputStream(fos);
           bos.write(bfile);
           return file;
       } catch (Exception e) {
           e.printStackTrace();
           return null;
       } finally {
           if (bos != null) {
               try {
                   bos.close();
               } catch (IOException e1) {
                   e1.printStackTrace();
               }
           }
           if (fos != null) {
               try {
                   fos.close();
               } catch (IOException e1) {
                   e1.printStackTrace();
               }
           }
       }
   }


   /**
    * 根据指定大小压缩图片
    *
    * @param imageBytes  源图片字节数组
    * @param desFileSize 指定图片大小，单位kb
    * @return 压缩质量后的图片字节数组
    */
   public static String compressPicForScale(String fileBase64String, long desFileSize) {
	   Base64.Decoder decoder = Base64.getDecoder();
       byte[] imageBytes = decoder.decode(fileBase64String);
       imageBytes=changeByte(imageBytes,desFileSize);
       Base64.Encoder encoder = Base64.getEncoder();
       String base64Str = encoder.encodeToString(imageBytes);
       return base64Str;
     
   }
   
   private static byte[] changeByte(byte[] imageBytes,long desFileSize){
       long srcSize = imageBytes.length;
       double accuracy = getAccuracy(srcSize / 1024);
       try {
           while (imageBytes.length > desFileSize * 1024) {
               ByteArrayInputStream inputStream = new ByteArrayInputStream(imageBytes);
               ByteArrayOutputStream outputStream = new ByteArrayOutputStream(imageBytes.length);
               Thumbnails.of(inputStream)
                       .scale(accuracy)
                       .outputQuality(accuracy)
                       .toOutputStream(outputStream);
               imageBytes = outputStream.toByteArray();
           }
       } catch (Exception e) {
    	   e.printStackTrace();
       }
       return imageBytes;

	   
   }

   /**
    * 自动调节精度(经验数值)
    *
    * @param size 源图片大小
    * @return 图片压缩质量比
    */
   private static double getAccuracy(long size) {
       double accuracy;
       if (size < 900) {
           accuracy = 0.85;
       } else if (size < 2047) {
           accuracy = 0.6;
       } else if (size < 3275) {
           accuracy = 0.44;
       } else {
           accuracy = 0.4;
       }
       return accuracy;
   }

   public static void main(String[] args) {
   	
   }
   
   }
