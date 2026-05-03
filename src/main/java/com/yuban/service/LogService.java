package com.yuban.service;

import com.yuban.pojo.LoginInfo;
import com.yuban.pojo.OperateLog;
import com.yuban.pojo.PageResult;

import java.util.List;

public interface LogService {
    PageResult<OperateLog> select(Integer page, Integer pageSize);
}
