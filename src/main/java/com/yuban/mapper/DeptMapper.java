package com.yuban.mapper;

import com.yuban.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface   DeptMapper {
    //查询所有部门的方法
    //@Results({
    //    @Result(column = "create_time", property = "createTime"),
    //    @Result(column = "update_time", property = "updateTime")
    //    //因为这两个名字对不上，导致映射不到前端，所以需要用注解提示springboot
    //})
    @Select("SELECT id,name,create_time,update_time from dept order by update_time desc")
    List<Dept> findAll();
    ////第二种方式，直接在Select里起别名
    //@Select("SELECT id,name,create_time createTime,update_time updateTime from dept order by  updateTime desc")
    //List<Dept> findAll1();
    //第三种方式，在yml开启驼峰命名映射，直接在yml文件里写camel

    @Select("SELECT id,name,create_time ,update_time from dept where id = #{id}")
    public Dept getId(Integer id);

    @Delete("DELETE from dept where id = #{id}")
    void deleteById(Integer id);

    @Insert("insert into dept(name,create_time ,update_time) values(#{name},#{createTime},#{updateTime})")
    public void add(Dept dept);

    @Update("update dept set name = #{name},update_time = #{updateTime} where id = #{id}")
    public void change(Dept dept);
}
