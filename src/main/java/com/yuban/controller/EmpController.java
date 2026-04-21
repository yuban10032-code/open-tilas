package com.yuban.controller;

import com.yuban.pojo.Emp;
import com.yuban.pojo.EmpQueryParam;
import com.yuban.pojo.PageResult;
import com.yuban.pojo.Result;
import com.yuban.service.EmpService;
import com.yuban.service.impl.EmpServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.regex.Pattern;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;
    //分页查询
    @GetMapping("/empsPage")
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "6") Integer pageSize,
                       String name, Integer gender,
                       @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate end){
        log.info("分页查询：{},{},{},{},{},{}",page,pageSize,name,gender,begin,end);
        PageResult<Emp> pageResult = empService.page(page,pageSize,name,gender,begin,end);
        return Result.success(pageResult);
    }
//    @GetMapping
//    public Result Page(@RequestParam(defaultValue = "1") Integer page,
//                       @RequestParam(defaultValue = "6") Integer pageSize,
//                       String name, Integer gender,
//                       @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate begin,
//                       @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate end){
//        log.info("高级分页查询：{}{}",page,pageSize);
//        PageResult<Emp> pageResult = empService.Page(page,pageSize,name,gender,begin,end);
//        return Result.success(pageResult);
//    }
    @GetMapping
    public Result Page(EmpQueryParam empQueryParam){
        log.info("高级分页查询：{}",empQueryParam);
        PageResult<Emp> pageResult = empService.Page(empQueryParam);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result save(@RequestBody Emp emp){
        log.info("新增员工：{}",emp);
        empService.save(emp);
        return Result.success();
    }
}
