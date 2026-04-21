package com.yuban.service.impl;

import com.yuban.mapper.DeptMapper;
import com.yuban.pojo.Dept;
import com.yuban.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;

    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    @Override
    public void deleteById(Integer id) {
        deptMapper.deleteById(id);
    }

    @Override
    public void add(Dept dept) {
        //1、获取当前时间
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        //2、调用Mapper接口方法插入数据
        deptMapper.add(dept);
    }

    @Override
    public Dept getId(Integer id) {
        return deptMapper.getId(id);
    }

    @Override
    public void change(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.change(dept);
    }
}
