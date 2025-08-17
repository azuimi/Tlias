package org.talis.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.talis.pojo.ClassQueryParam;
import org.talis.pojo.Clazz;

import java.util.List;

@Mapper
public interface ClassMapper {
    @Select("select count(*) from clazz")
    Integer count();

    List<Clazz> findAll(ClassQueryParam classQueryParam);

    //根据id删除班级信息
    @Delete("delete from clazz where id=#{id}")
    void delete(Integer id);

    void add(Clazz clazz);
    @Select("select c.* ,e.name masterName from clazz c left join emp e on c.master_id=e.id where c.id=#{id}")
    Clazz findById(Integer id);

    void update(Clazz clazz);
    @Select("select * from clazz")
    List<Clazz> findAllin();
}
