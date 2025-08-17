package org.talis.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.talis.pojo.Result;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {
    @PostMapping("/upload")
    public Result Upload(String name, Integer age, MultipartFile file) throws IOException {
        log.info("接收参数：{},{},{}",name,age,file);
        //保存文件
        String originalFilename = file.getOriginalFilename();
        String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
        String fileName = UUID.randomUUID().toString()+ext;
        file.transferTo(new File("E:/TempImages/"+ fileName));
        return Result.success();
    }
}

