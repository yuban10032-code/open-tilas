package com.yuban.service.impl;

import com.yuban.mapper.EmpMapper;
import com.yuban.pojo.JobOption;
import com.yuban.pojo.StudentDegreeData;
import com.yuban.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Override
    public JobOption getEmpJobData() {
        //1、调用mapper接口获取数据
        List<Map<String,Object>> list = empMapper.countEmpJobData();
        //2、组装结果
        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> datalist = list.stream().map(dataMap -> dataMap.get("num")).toList();
        return new JobOption(jobList,datalist);
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.countEmpGenderData();
    }

    @Override
    public List<StudentDegreeData> getStudentDegreeData() {
        return empMapper.countStudentDegreeData();
    }
}
