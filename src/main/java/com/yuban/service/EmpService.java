package com.yuban.service;

import com.yuban.pojo.Emp;
import com.yuban.pojo.EmpQueryParam;
import com.yuban.pojo.PageResult;

import java.time.LocalDate;

public interface EmpService {
    PageResult<Emp> Page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin,LocalDate end);
    PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);
    PageResult<Emp> Page(EmpQueryParam empQueryParam);

    void save(Emp emp);
}
