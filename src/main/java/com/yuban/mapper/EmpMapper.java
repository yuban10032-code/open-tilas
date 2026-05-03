package com.yuban.mapper;

import com.yuban.pojo.Emp;
import com.yuban.pojo.EmpQueryParam;
import com.yuban.pojo.LogEmp;
import com.yuban.pojo.StudentDegreeData;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

//这是员工信息的Mapper
@Mapper
public interface EmpMapper {
    //查询总记录数量
    @Select("select count(*) from emp e,dept d where e.dept_id = d.id;")
    public long count();
    //查询每个页数的记录数
    @Select("        select e.*,d.name from emp e left join dept d on e.dept_id = d.id\n" +
            "        where e.username like concat('%',#{name},'%') and\n" +//这个concat可以避免#{}失效
            "        e.gender = #{gender} and\n" +
            "        e.entry_date between #{begin} and #{end}\n" +
            "        order by e.update_time desc")
    public List<Emp> list(Integer start, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);

    public List<Emp> EMP_LIST(EmpQueryParam empQueryParam);

    public List<Emp> EMP_LIST(String name, Integer gender, LocalDate begin, LocalDate end);

    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into emp( username, password, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) values (#{username},#{password},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    public void insert(Emp emp);


    public void deleteByte(List<Integer> ids);


    public Emp getInfo(Integer id);


    public void updateById(Emp emp);

    //select job , count(*) from emp
    //job对的是数字，如果想要数字对应具体的job,可以用case 表达式 when val1 then result1 wen val2 then result2....
    public List<Map<String,Object>> countEmpJobData();

    public List<Map<String,Object>> countEmpGenderData();

    List<StudentDegreeData> countStudentDegreeData();

    LogEmp selectByUsernameAndPassword(LogEmp emp);
}
