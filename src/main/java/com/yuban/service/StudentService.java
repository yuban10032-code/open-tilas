package com.yuban.service;

import com.yuban.pojo.PageResult;
import com.yuban.pojo.SelectStudent;
import com.yuban.pojo.Student;

import java.util.List;

public interface StudentService {
    PageResult<Student> selectStudent(SelectStudent selectStudent);

    void deleteStudent(List<Integer> ids);

    void insertStudent(Student student);

    Student selectIdStudent(Integer id);

    void updateStudent(Student student);

    void updateViolationStudent(Integer id, Integer score);
}
