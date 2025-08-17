package org.talis.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.talis.mapper.StudentMapper;
import org.talis.pojo.Student;
import org.talis.pojo.StudentPageResult;
import org.talis.pojo.StudentQueryParam;
import org.talis.service.StudentService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceimpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    @Override
    public StudentPageResult<Student> page(StudentQueryParam studentQueryParam) {
        Integer total=studentMapper.count();
        studentQueryParam.setStart((studentQueryParam.getPage()-1)*studentQueryParam.getPageSize());
        List<Student> rows=studentMapper.page(studentQueryParam);
        return new StudentPageResult<>(total,rows);
    }

    @Override
    public void deleteByIds(List<Integer> ids) {
        studentMapper.deleteByIds(ids);
    }

    @Override
    public void insert(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        student.setCreateTime(LocalDateTime.now());
        studentMapper.insert(student);
    }

    @Override
    public Student findById(Integer id) {
        return studentMapper.findById(id);
    }

    @Override
    public void update(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.update(student);
    }

    @Override
    public void updateViolation(Integer id, Integer score) {
        LocalDateTime updateTime = LocalDateTime.now();
        studentMapper.updateViolation(id,score,updateTime);
    }
}
