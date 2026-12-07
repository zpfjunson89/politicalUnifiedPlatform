package com.renhang.iot.common.util;

import org.springframework.stereotype.Component;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

@Component
public class FileHashServiceUtils {
    
    /**
     * 计算文件的MD5哈希值
     */
    public String getFileMD5(String filePath) throws IOException, NoSuchAlgorithmException {
        return calculateFileHash(filePath, "MD5");
    }
    
    /**
     * 计算文件的SHA-256哈希值
     */
    public String getFileSHA256(String filePath) throws IOException, NoSuchAlgorithmException {
        return calculateFileHash(filePath, "SHA-256");
    }
    
    /**
     * 计算文件的SHA-1哈希值
     */
    public String getFileSHA1(String filePath) throws IOException, NoSuchAlgorithmException {
        return calculateFileHash(filePath, "SHA-1");
    }
    
    private String calculateFileHash(String filePath, String algorithm) 
            throws IOException, NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance(algorithm);
        
        try (FileInputStream fis = new FileInputStream(filePath)) {
            byte[] byteArray = new byte[1024];
            int bytesCount;
            
            while ((bytesCount = fis.read(byteArray)) != -1) {
                digest.update(byteArray, 0, bytesCount);
            }
        }
        
        byte[] bytes = digest.digest();
        return HexFormat.of().formatHex(bytes);
    }
}