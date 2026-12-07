package com.renhang.iot.common.util;
import net.coobird.thumbnailator.Thumbnails;
import org.springframework.web.multipart.MultipartFile;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;

/**
 * 压缩图片
 *
 * @author zhangpenghui
 * @date 18/2/6 17:49
 * @since v1.0.0
 */
public class SmallPictureUtils {
    /**
     * 压缩图片
     * @return
     */
    public static MultipartFile byte2Base64StringFun(MultipartFile fileImg){

            Base64.Encoder encoder = Base64.getEncoder();
            String imgData1 = null;
            try {
                byte[] imgData =compressPicForScale(convertFileToBase64(fileImg),100);
                imgData1 = "data:"+fileImg.getContentType()+";base64,"+encoder.encodeToString(imgData);
                MultipartFile def = base64ToMultipart(imgData1);
                return def;
            } catch (Exception e) {
                e.printStackTrace();
            }
        return null;
    }
    public static byte[] convertFileToBase64(MultipartFile file) {
        byte[] data = null;
 		try {
 			data = file.getBytes();
 		} catch (IOException e) {
 			e.printStackTrace();
 		}

        return data;
    }
    /**
     * base64 转MultipartFile
     * @param base64
     * @return
     */
    private static MultipartFile base64ToMultipart(String base64) {
        // 注意base64是否有头信息，如：data:image/jpeg;base64,。。。
		String[] baseStrs = base64.split(",");
		Base64.Decoder decoder = Base64.getDecoder();
		byte[] b = new byte[0];
		b = decoder.decode(baseStrs[1]);
 
		for(int i = 0; i < b.length; ++i) {
		    if (b[i] < 0) {
		        b[i] += 256;
		    }
		}
		return new BASE64DecodedMultipartFile(b, baseStrs[0]);
    }
    /**
     * 根据指定大小压缩图片
     *
     * @param imageBytes  源图片字节数组
     * @param desFileSize 指定图片大小，单位kb
     * @return 压缩质量后的图片字节数组
     */
    private static byte[] compressPicForScale(byte[] imageBytes, long desFileSize) {
        if (imageBytes == null || imageBytes.length <= 0 || imageBytes.length < desFileSize * 1024) {
            return imageBytes;
        }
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
}
