package com.yuban.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.yuban.mapper.EmpExprMapper;
import com.yuban.mapper.EmpMapper;
import com.yuban.pojo.*;
import com.yuban.service.EmpService;
import com.yuban.utils.JwtUtils;
import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.beans.Transient;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;

    @Override
    public PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin,LocalDate end) {
        Long total = empMapper.count();
        Integer start = (page - 1) * pageSize;
        List<Emp> rows = empMapper.list(start,pageSize,name,gender,begin,end);
        return new PageResult<Emp>(total,rows);
    }

    @Override
    public PageResult<Emp> Page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin,LocalDate end) {
        //1、设置分页参数
        PageHelper.startPage(page,pageSize);
        //2、执行查询操作
        List<Emp> empList = empMapper.EMP_LIST(name,gender,begin,end);
        //3、解析成果，获取total参数
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }

    @Override
    public PageResult<Emp> Page(EmpQueryParam empQueryParam){
        //1、设置分页参数
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());
        //2、执行查询操作
        List<Emp> empList = empMapper.EMP_LIST(empQueryParam);
        //3、解析成果，获取total参数
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }

    @Transactional(rollbackFor = {Exception.class}) //spring框架提供的事务控制，且用rollcackFor让回滚目标设置为全部异常
    @Override
    public void save(Emp emp) {
        //为了防止一个任务成功，一个任务失败，导致emp进表，工作经历没进表的结果，我们需要进行事务操作
        //开启事务
        //保存员工的基本信息
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insert(emp);
        //保存工作经历
        List<EmpExpr> exprList = emp.getEmpExprs();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr -> {
                empExpr.setEmpId(emp.getId());
            });
            empExprMapper.insertBatch(exprList);
        }
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void delete(List<Integer> ids) {
        empMapper.deleteByte(ids);
    }

    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getInfo(id);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void update(Emp emp) {
        //1、根据id修改员工的基本信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
        //2、根据id修改员工的工作经历信息（对于非id，这种一对多多表进行更行，先删除后添加）
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));
        List<EmpExpr> exprList = emp.getEmpExprs();//从emp中把exprList取出来
        if(!CollectionUtils.isEmpty(exprList)){//collectionutils：安全地判断集合是否为空，spring提供的框架
            exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId()));//给每个exprList中的对象添加EmpId（前端没传这个）
            empExprMapper.insertBatch(exprList);
        }
    }

    @Override
    public LoginInfo getLogin(LogEmp emp) {
        LogEmp e = empMapper.selectByUsernameAndPassword(emp);

        if(e != null){
            Map<String,Object> claims = new HashMap<>();
            claims.put("id",e.getId());
            claims.put("username",e.getUsername());
            String token = JwtUtils.generateToken(claims);
            e.setToken(token);
            return new LoginInfo(e.getId(),e.getUsername(),e.getToken());
        }
        return null;
    }
}
