package com.yuban.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.yuban.mapper.ClazzMapper;
import com.yuban.pojo.Clazz;
import com.yuban.pojo.ClazzPage;
import com.yuban.pojo.ClazzPageResult;
import com.yuban.pojo.ClazzSelect;
import com.yuban.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;

    @Override
    public ClazzPageResult<ClazzPage> selectClazz(ClazzSelect clazzSelect) {
        //分页：
        PageHelper.startPage(clazzSelect.getPage(),clazzSelect.getPageSize());
        //执行查询操作：
        List<ClazzPage> list = clazzMapper.selectClazz(clazzSelect);
        //集合到一块
        Page<ClazzPage> p = (Page<ClazzPage>) list;
        return new ClazzPageResult<ClazzPage>(p.getTotal(),p.getResult()) ;
    }

    @Override
    public void deleteClazz(Integer id) {
        clazzMapper.deleteClazz(id);
    }

    @Override
    public void addClazz(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazz.setCreateTime(LocalDateTime.now());
        clazzMapper.addClazz(clazz);
    }

    @Override
    public Clazz selectIdClazz(Integer id) {
        return clazzMapper.selectIdClazz(id);
    }

    @Override
    public void updateClazz(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.updateClazz(clazz);
    }

    @Override
    public List<Clazz> selectAllClazz() {
        List<Clazz> list = clazzMapper.selectAllClazz();
        return list;
    }
}
