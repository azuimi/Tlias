package org.talis.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.talis.pojo.Emp;
import org.talis.pojo.EmpQueryParam;
import org.talis.pojo.PageResult;
import org.talis.pojo.Result;
import org.talis.service.EmpService;

import java.util.List;

@RestController
@RequestMapping("/emps")
@Slf4j
public class EmpController {
    @Autowired
    private EmpService empService;
    @GetMapping
    public Result page(EmpQueryParam empQueryParam)
    {
        log.info("分页查询"+ empQueryParam);
        PageResult<Emp> pageResult=empService.page(empQueryParam);
        return Result.success(pageResult);
    }
    @PostMapping
    public Result save (@RequestBody Emp emp)
    {
        log.info("新增员工：{}",emp);
        empService.save(emp);
        return Result.success();
    }
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids)
    {
        log.info("删除员工:{}",ids);
        empService.delete(ids);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id)
    {
        log.info("getById:{}",id);
        Emp emp =empService.getById(id);
        return Result.success(emp);
    }
    @PutMapping
    public Result update(@RequestBody Emp emp)
    {
        log.info("update:{}",emp);
        empService.update(emp);
        return Result.success();
    }
    @GetMapping("/list")
    public Result findMaster()
    {
        log.info("findMaster");
        List<Emp> list =empService.findMaster();
        return Result.success(list);
    }
}
