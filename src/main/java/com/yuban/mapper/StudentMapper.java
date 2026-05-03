package com.yuban.mapper;

import com.yuban.pojo.SelectStudent;
import com.yuban.pojo.Student;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StudentMapper {
    List<Student> selectStudent(SelectStudent selectStudent);

    void deleteStudent(List<Integer> ids);

    void insertStudent(Student student);

    Student selectIdStudent(Integer id);

    void updateStudent(Student student);

    void updateViolationScoreStudent(Integer id, Integer score);
}
