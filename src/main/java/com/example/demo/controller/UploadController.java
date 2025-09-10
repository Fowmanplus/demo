package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;

@RestController
@RequestMapping("/admin")
public class UploadController {

    // 上传文件保存路径（项目静态目录下的images/uploaded）
    private final String uploadDir = System.getProperty("user.dir") + "/src/main/resources/static/images/uploaded/";

    @PostMapping("/uploadImage")
    public ResponseEntity<?> uploadImage(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("请选择文件");
        }
        try {
            // 创建目录（如果不存在）
            File dir = new File(uploadDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            // 清理文件名，防止路径穿越漏洞
            String originalFilename = StringUtils.cleanPath(file.getOriginalFilename());

            // 拼接文件名，防止重名，这里用当前时间戳+原文件名
            String filename = System.currentTimeMillis() + "_" + originalFilename;

            Path filePath = Paths.get(uploadDir, filename);

            // 保存文件到本地
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // 返回图片访问路径，前端用这个路径访问图片
            String fileUrl = "/images/uploaded/" + filename;

            return ResponseEntity.ok(fileUrl);
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("上传失败");
        }
    }
}
