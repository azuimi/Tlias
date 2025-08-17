package org.talis.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.talis.pojo.Emp;
import org.talis.pojo.EmpQueryParam;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
    @Select("SELECT count(*) from emp")
    public Long count();

    public List<Emp> findAll(EmpQueryParam empQueryParam);
    @Options(useGeneratedKeys = true,keyProperty = "id")
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) " +
            "values(#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);

    //根据id批量删除员工
    void deleteByIds(List<Integer> ids);
//    根据id获取到员工的基本信息和工作经历信息
    Emp getById(Integer id);

    void updateById(Emp emp);

    List<Map<String,Object>> getEmpJobData();

    List<Map<String, Object>> getEmpGenderData();
    @Select("select * from emp where job=1")
    List<Emp> findMaster();
    @Select("select * from emp where username=#{username} and password=#{password}")
    Emp SelectUsernameAndPassword(Emp emp);
}
