package org.talis.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.talis.pojo.Student;
import org.talis.pojo.StudentQueryParam;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    @Select("select count(1) from student")
    Integer count();

    List<Student> page(StudentQueryParam studentQueryParam);

    void deleteByIds(List<Integer> ids);

    @Insert("insert into student(name, no, gender, phone, id_card, is_college, address, degree, graduation_date, clazz_id, create_time, update_time)" +
            "values (#{name} ,#{no},#{gender},#{phone},#{idCard},#{isCollege},#{address},#{degree}, #{graduationDate},#{clazzId},#{createTime},#{updateTime} )")
    void insert(Student student);
    @Select("select * from student where id=#{id}")
    Student findById(Integer id);

    void update(Student student);

    void updateViolation(Integer id, Integer score, LocalDateTime updateTime);

    List<Map<String, Object>> getStudentDegreeData();

    List<Map<String, Object>> getStudentCountData();
}
