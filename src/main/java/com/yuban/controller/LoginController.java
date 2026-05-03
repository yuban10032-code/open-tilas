package com.yuban.controller;

import com.yuban.pojo.Emp;
import com.yuban.pojo.LogEmp;
import com.yuban.pojo.LoginInfo;
import com.yuban.pojo.Result;
import com.yuban.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequestMapping("/login")
@RestController
public class LoginController {
    @Autowired
    private EmpService empService;
    @PostMapping
    public Result login(@RequestBody LogEmp emp){
        log.info("登录{}",emp);
        LoginInfo loginInfo = empService.getLogin(emp);
        if(loginInfo != null){
            return Result.success(loginInfo);
        }
        return Result.error("用户名或密码错误");
    }

}
