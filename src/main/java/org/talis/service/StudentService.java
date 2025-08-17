package org.talis.service;

import org.talis.pojo.Student;
import org.talis.pojo.StudentPageResult;
import org.talis.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {
    StudentPageResult<Student> page(StudentQueryParam studentQueryParam);

    void deleteByIds(List<Integer> ids);

    void insert(Student student);

    Student findById(Integer id);

    void update(Student student);

    void updateViolation(Integer id, Integer score);
}
