package com.yuban.controller;

import com.yuban.pojo.Result;
import com.yuban.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {
//    @PostMapping("/upload") //接收文件
//    public Result upload(String name, Integer age, MultipartFile file) throws IOException { //spring框架提供的文件格式
//        log.info("接收到的{}{}{}", name, age, file);
//        String originalFilename = file.getOriginalFilename();//获取文件名称
//
//        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
//        String newFilename = UUID.randomUUID().toString() + extension;//获得文件的扩展名
//
//        file.transferTo(new File("D:/360Downloads/Software/" + newFilename));//将文件保存到本地目录
//        return Result.success();
//    }
    //将文件上传到OSS阿里云的平台，通过url可以找到图片
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("文件上传：{}",file.getOriginalFilename());
        //将文件交由OSS管理
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传OSS，{}",url);
        return Result.success(url);
    }
}
