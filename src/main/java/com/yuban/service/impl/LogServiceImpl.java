package com.yuban.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.yuban.mapper.OperateLogMapper;
import com.yuban.pojo.LoginInfo;
import com.yuban.pojo.OperateLog;
import com.yuban.pojo.PageResult;
import com.yuban.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogServiceImpl implements LogService {
    @Autowired
    private OperateLogMapper operateLogMapper;
    @Override
    public PageResult<OperateLog> select(Integer page, Integer pageSize) {
        PageHelper.startPage(page,pageSize);
        List<OperateLog> list = operateLogMapper.select();
        Page<OperateLog> p = (Page<OperateLog>) list;
        return new PageResult<OperateLog>(p.getTotal(),p.getResult());
    }
}
