package com.yuban.controller;

import com.yuban.pojo.Dept;
import com.yuban.pojo.Result;
import com.yuban.service.DeptService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.yuban.pojo.Result.success;
@Slf4j
@RestController
public class DeptController {
//日志：
    //private static final Logger log = LoggerFactory.getLogger(DeptController.class);
    @Autowired
    private DeptService deptService;
//查询所有的数据
    @GetMapping("/depts")
    public Result list(){
        log.info("查询全部部门数据");
        List<Dept> deptList =  deptService.findAll();
        return Result.success(deptList);
    }
//根据id查询数据
    @GetMapping("/depts/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("根据{}查询部门", id);
        Dept dept = deptService.getId(id);
        return Result.success(dept);
    }

    //当你的请求删除的网址是:http://localhost:8080?id=8怎么获取这个id，然后进行删除行为
    //获得参数的方式
    //方式一：
    //通过HttpServletRequest获得id
    //@DeleteMapping("/depts")
    //public Result delete(HttpServletRequest request){
    //    String idStr = request.getParameter("id");//获取网页（http）输入过来的id
    //    int id = Integer.parseInt(idStr);
    //    System.out.println("删除成功");
    //    return Result.success();
    //}
    //方式二：
    //通过RequestParam注解获得id
    //@DeleteMapping("/depts")              //这个required意思是网址可以不用写id
    //public Result delete(@RequestParam(value = "id",required = false) Integer deptId){
    //    System.out.println("根据id删除部门"+deptId);
    //    return Result.success();
    //}
    //方式三：
    @DeleteMapping("/depts")//当这个服务器形参名字和方法形参名字一致时可以省略注解
    public Result delete(Integer id){
        log.info("根据id删除部门{}",id);
        deptService. deleteById(id);
        return Result.success();
    }


//新增数据
    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept){//当我们用POST或PUT的时候，需要接收.josn格式的数据，这个时候就需要@RequestBody接收
        log.info("新增{}" , dept);
        deptService.add(dept);
        return success();
    }

//修改数据
    @PutMapping("/depts")
    public Result change(@RequestBody Dept dept){
        log.info("修改{}" ,dept.getId());
        deptService.change(dept);
        return success();
    }
}
