package com.internship.service.common;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileService {

    /**
     * 保存上传的文件
     * @param file 上传文件
     * @param subDir 子目录（如 image, file）
     * @return 存储后的文件名
     */
    String saveFile(MultipartFile file, String subDir) throws IOException;

    /**
     * 删除文件
     * @param fileUrl 文件访问路径或存储路径
     * @return 是否删除成功
     */
    boolean deleteFile(String fileUrl);
}