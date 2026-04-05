package com.internship.controller.common;

import com.internship.utils.FileUploadUtil;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/upload")
@Tag(name = "文件上传接口", description = "图片、附件上传")
public class UploadController {

    @Value("${upload.path}")
    private String uploadPath;

    @Value("${upload.url-prefix:http://localhost:8080/uploads/}")
    private String urlPrefix;

    @Autowired
    private FileUploadUtil fileUploadUtil;

    @PostMapping("/image")
    @Operation(summary = "上传图片")
    public Result<Map<String, String>> uploadImage(@RequestParam("file") MultipartFile file) throws IOException {
        String relativePath = fileUploadUtil.saveFile(file, "image");
        String fileUrl = fileUploadUtil.getFileUrl(relativePath);
        Map<String, String> data = new HashMap<>();
        data.put("url", fileUrl);
        data.put("fileName", relativePath);
        return Result.success(data);
    }

    @PostMapping("/file")
    @Operation(summary = "上传文件（通用）")
    public Result<Map<String, String>> uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        String relativePath = fileUploadUtil.saveFile(file, "file");
        String fileUrl = fileUploadUtil.getFileUrl(relativePath);
        Map<String, String> data = new HashMap<>();
        data.put("url", fileUrl);
        data.put("fileName", relativePath);
        return Result.success(data);
    }
}