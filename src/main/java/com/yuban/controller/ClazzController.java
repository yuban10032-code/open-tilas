package com.yuban.controller;

import com.yuban.pojo.*;
import com.yuban.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/clazzs")
@RestController
public class ClazzController {
    @Autowired
    private ClazzService clazzService;
    //3.1班级查询
    @GetMapping
    public Result selectClazz(ClazzSelect clazzSelect){//  @RequestParam ClazzSelect clazzSelect 不是标准写法。@RequestParam 用于单个参数，GET 请求的 queryString 绑定到对象应该用@ModelAttribute 或干脆不写。
        log.info("查询班级，第{}页，每页共{}行数据",clazzSelect.getPage(),clazzSelect.getPageSize());
        ClazzPageResult<ClazzPage> clazzPageResult = clazzService.selectClazz(clazzSelect);
        return Result.success(clazzPageResult);
    }
    //3.2删除班级
    @DeleteMapping("/{id}")
    public Result deleteClazz(@PathVariable Integer id){
        log.info("删除{}号班级",id);
        clazzService.deleteClazz(id);
        return Result.success();
    }
    //3.3增加班级
    @PostMapping
    public Result addClazz(@RequestBody Clazz clazz){
        log.info("增加班级");
        clazzService.addClazz(clazz);
        return Result.success();
    }
    //3.4根据id查询信息
    @GetMapping("/{id}")
    public Result selectIdClazz(@PathVariable Integer id){
        log.info("根据{}查询信息",id);
        Clazz clazz = clazzService.selectIdClazz(id);
        return Result.success(clazz);
    }
    //3.5修改班级
    @PutMapping
    public Result updateClazz(@RequestBody Clazz clazz){
        log.info("修改班级的数据信息");
        clazzService.updateClazz(clazz);
        return Result.success();
    }
    //3.6查询所有班级
    @GetMapping("/list")
    public Result selectAllClazz(){
        log.info("查询所有班级");
        List<Clazz> list = clazzService.selectAllClazz();
        return Result.success(list);
    }
}
