package com.yuban.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.yuban.mapper.StudentMapper;
import com.yuban.pojo.PageResult;
import com.yuban.pojo.SelectStudent;
import com.yuban.pojo.Student;
import com.yuban.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    @Override
    public PageResult<Student> selectStudent(SelectStudent selectStudent) {
        PageHelper.startPage(selectStudent.getPage(),selectStudent.getPageSize());
        List<Student> list = studentMapper.selectStudent(selectStudent);
        Page<Student> p = (Page<Student>) list;
        return new PageResult<>(p.getTotal(),p.getResult());
    }

    @Override
    public void deleteStudent(List<Integer> ids) {
        studentMapper.deleteStudent(ids);
    }

    @Override
    public void insertStudent(Student student) {
        studentMapper.insertStudent(student);
    }

    @Override
    public Student selectIdStudent(Integer id) {

        return studentMapper.selectIdStudent(id);
    }

    @Override
    public void updateStudent(Student student) {
        studentMapper.updateStudent(student);
    }

    @Override
    public void updateViolationStudent(Integer id, Integer score) {
        studentMapper.updateViolationScoreStudent(id,score);
    }
}
