package org.talis.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.talis.pojo.Result;
import org.talis.pojo.Student;
import org.talis.pojo.StudentPageResult;
import org.talis.pojo.StudentQueryParam;
import org.talis.service.StudentService;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam){
        log.info("page retrive");
        StudentPageResult<Student> res=studentService.page(studentQueryParam);
        return Result.success(res);
    }
    @DeleteMapping("/{ids}")
    public Result deleteByIDs(@PathVariable List<Integer> ids)
    {
        log.info("deleteByIDs {}",ids);
        studentService.deleteByIds(ids);
        return Result.success();
    }
    @PostMapping
    public Result insert(@RequestBody Student student)
    {
        log.info("新增学生 {}",student);
        studentService.insert(student);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result findById(@PathVariable Integer id){
        log.info("findById {}",id);
        Student res=studentService.findById(id);
        return Result.success(res);
    }
    @PutMapping
    public Result update(@RequestBody Student student)
    {
        log.info("update {}",student);
        studentService.update(student);
        return Result.success();
    }
    @PutMapping("/violation/{id}/{score}")
    public Result updateViolation(@PathVariable Integer id, @PathVariable Integer score)
    {
        log.info("update violation {} {}",id,score);
        studentService.updateViolation(id,score);
        return Result.success();
    }
}
