package com.yuban.service;

import com.yuban.pojo.Dept;

import java.util.List;

public interface DeptService {
    List<Dept> findAll();

    void deleteById(Integer id);

    void add(Dept dept);

    Dept getId(Integer id);

    void change(Dept dept);
}
