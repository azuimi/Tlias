package org.talis.mapper;

import org.apache.ibatis.annotations.*;
import org.talis.pojo.Dept;

import java.util.List;

@Mapper
public interface DeptMapper {
    @Select("SELECT id, name, create_time, update_time from dept order by update_time desc")
    List<Dept> findAll();

    @Delete("DELETE FROM dept where id=#{id}")
    void DeletebyDept(Integer id);

    @Insert("Insert Into dept(name,create_time,update_time) values (#{name},#{createTime},#{updateTime})")
    void AddDept(Dept dept);
    @Select("SELECT * FROM dept where id=#{id}")
    Dept FindById(Integer id);

    @Update("update dept set name=#{name}, update_time=#{updateTime} where id=#{id}" )
    void Update(Dept dept);
}
