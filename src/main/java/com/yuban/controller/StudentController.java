package com.yuban.controller;

import com.yuban.pojo.PageResult;
import com.yuban.pojo.Result;
import com.yuban.pojo.SelectStudent;
import com.yuban.pojo.Student;
import com.yuban.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;
    @GetMapping
    public Result selectStudent(SelectStudent selectStudent){
        log.info("查询学生");
        PageResult<Student> list = studentService.selectStudent(selectStudent);
        return Result.success(list);
    }

    @DeleteMapping("/{ids}")
    public Result deleteStudent(@PathVariable List<Integer> ids){
        log.info("删除学员");
        studentService.deleteStudent(ids);
        return Result.success();
    }

    @PostMapping
    public Result insertStudent(@RequestBody Student student){
        log.info("增加员工");
        studentService.insertStudent(student);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result selectIdStudent(@PathVariable Integer id){
        log.info("根据id查找学生信息{}",id);
        Student student = studentService.selectIdStudent(id);
        return Result.success(student);
    }

    @PutMapping
    public Result updateStudent(@RequestBody Student student){
        log.info("修改学员信息");
        studentService.updateStudent(student);
        return Result.success();
    }

    @PutMapping("/violation/{id}/{score}")
    public Result updateViolationStudent(@PathVariable Integer id,@PathVariable Integer score){
        log.info("给学员扣分");
        studentService.updateViolationStudent(id,score);
        return Result.success();
    }
}
