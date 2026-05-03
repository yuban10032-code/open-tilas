package com.yuban.service;

import com.yuban.pojo.JobOption;
import com.yuban.pojo.StudentDegreeData;

import java.util.List;
import java.util.Map;

public interface ReportService {
    JobOption getEmpJobData();

    List<Map<String, Object>> getEmpGenderData();

    List<StudentDegreeData> getStudentDegreeData();
}
