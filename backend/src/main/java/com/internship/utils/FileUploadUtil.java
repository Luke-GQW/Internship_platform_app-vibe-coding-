package com.internship.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Slf4j
@Component
public class FileUploadUtil {

    @Value("${upload.path}")
    private String uploadPath;

    @Value("${upload.url-prefix:http://localhost:8080/uploads/}")
    private String urlPrefix;

    /**
     * 保存文件到本地
     * @param file 上传的文件
     * @param subDir 子目录（如 image, material）
     * @return 文件访问相对路径
     */
    public String saveFile(MultipartFile file, String subDir) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("上传文件为空");
        }
        // 构建完整目录
        String dirPath = uploadPath + File.separator + subDir;
        File dir = new File(dirPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        // 生成唯一文件名
        String originalName = file.getOriginalFilename();
        String suffix = originalName.substring(originalName.lastIndexOf("."));
        String fileName = UUID.randomUUID() + suffix;
        Path filePath = Paths.get(dirPath, fileName);
        // 保存文件
        Files.copy(file.getInputStream(), filePath);
        log.info("文件保存成功: {}", filePath);
        return "/uploads/" + subDir + "/" + fileName;
    }

    /**
     * 删除文件
     * @param fileUrl 文件访问路径（相对路径，如 /uploads/image/xxx.jpg）
     * @return 是否删除成功
     */
    public boolean deleteFile(String fileUrl) {
        if (fileUrl == null || fileUrl.trim().isEmpty()) {
            return true;
        }
        // 提取相对路径部分，去掉 /uploads/
        String relativePath = fileUrl.startsWith("/uploads/") ? fileUrl.substring(9) : fileUrl;
        Path filePath = Paths.get(uploadPath, relativePath);
        try {
            return Files.deleteIfExists(filePath);
        } catch (IOException e) {
            log.error("删除文件失败: {}", filePath, e);
            return false;
        }
    }

    /**
     * 获取文件访问URL
     */
    public String getFileUrl(String relativePath) {
        return urlPrefix + (relativePath.startsWith("/uploads/") ? relativePath.substring(9) : relativePath);
    }
}