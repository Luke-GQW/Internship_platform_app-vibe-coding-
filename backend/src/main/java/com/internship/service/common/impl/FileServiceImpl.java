package com.internship.service.common.impl;

import com.internship.service.common.FileService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Slf4j
@Service
public class FileServiceImpl implements FileService {

    @Value("${upload.path}")
    private String uploadPath;

    @Override
    public String saveFile(MultipartFile file, String subDir) throws IOException {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("上传文件为空");
        }
        // 构建存储目录
        String baseDir = uploadPath + File.separator + subDir;
        File dir = new File(baseDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        // 生成唯一文件名
        String originalName = file.getOriginalFilename();
        String suffix = originalName.substring(originalName.lastIndexOf("."));
        String fileName = UUID.randomUUID().toString() + suffix;
        Path filePath = Paths.get(baseDir, fileName);
        Files.copy(file.getInputStream(), filePath);
        return fileName;
    }

    @Override
    public boolean deleteFile(String fileUrl) {
        // 根据实际存储路径删除
        // 这里简单实现，假设 fileUrl 是相对路径
        try {
            Path path = Paths.get(uploadPath, fileUrl);
            return Files.deleteIfExists(path);
        } catch (IOException e) {
            log.error("删除文件失败: {}", e.getMessage());
            return false;
        }
    }
}