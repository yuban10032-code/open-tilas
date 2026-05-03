package com.yuban.controller;

import com.yuban.pojo.LoginInfo;
import com.yuban.pojo.OperateLog;
import com.yuban.pojo.PageResult;
import com.yuban.pojo.Result;
import com.yuban.service.LogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/log")
public class LogController {
    @Autowired
    private LogService logService;

    @GetMapping("/page")
    public Result select(@RequestParam Integer page,@RequestParam Integer pageSize){
        log.info("查询日志");
        PageResult<OperateLog> list = logService.select(page,pageSize);
        return Result.success(list);
    }
}
