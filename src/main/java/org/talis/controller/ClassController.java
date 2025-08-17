package org.talis.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.talis.pojo.ClassPageResult;
import org.talis.pojo.ClassQueryParam;
import org.talis.pojo.Clazz;
import org.talis.pojo.Result;
import org.talis.service.ClassService;

import java.util.List;

@RestController
@Slf4j
@RequestMapping
public class ClassController {
    @Autowired
    private ClassService classService;
    @GetMapping("/clazzs")
    public Result findAll(ClassQueryParam classQueryParam){
        log.info("分页展示全部班级数据");
        ClassPageResult<Clazz> res = classService.findAll(classQueryParam);
        return Result.success(res);
    }
    @DeleteMapping("/clazzs/{id}")
    public Result delete(@PathVariable Integer id){
        log.info("根据id删除班级：{}",id);
        classService.delete(id);
        return Result.success();
    }
    @PostMapping("/clazzs")
    public Result add(@RequestBody Clazz clazz){
    log.info("新增班级：{}",clazz);
    classService.add(clazz);
    return Result.success();
    }
    @GetMapping("/clazzs/{id}")
    public Result findById(@PathVariable Integer id){
        log.info("查找ID为 {} 的班级",id);
        Clazz res=classService.findById(id);
        return Result.success(res);
    }
    @PutMapping("/clazzs")
    public Result update(@RequestBody Clazz clazz){
        classService.update(clazz);
        return Result.success();
    }
    @GetMapping("/clazzs/list")
    public Result findAllin(){
        List<Clazz> res=classService.findAllin();
    return Result.success(res);
    }
}
