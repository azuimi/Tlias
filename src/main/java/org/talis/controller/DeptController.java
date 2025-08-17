package org.talis.controller;

import lombok.extern.slf4j.Slf4j;
import lombok.extern.slf4j.XSlf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.talis.anno.Log;
import org.talis.pojo.Dept;
import org.talis.pojo.Result;
import org.talis.service.DeptService;

import java.util.List;

@RestController
@Slf4j
public class DeptController {
    //private static final Logger logger = LoggerFactory.getLogger(DeptController.class);
    @Autowired
    private DeptService deptService;
    //@RequestMapping(value = "/depts",method = RequestMethod.GET)
    @GetMapping("/depts")
    public Result list()
    {
        log.info("查询全部部门数据");
        List<Dept> deptList= deptService.findAll();
        return Result.success(deptList);
    }
    @Log
    @DeleteMapping("/depts")
    public Result delete(@RequestParam("id") Integer id)
    {
        log.info("根据id删除部门:{}",id);
        deptService.DeletebyDept(id);
        return Result.success();
    }
    @Log
    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept)
    {
        log.info("增加部门:{}", dept.getName());
        deptService.AddDept(dept);
        return Result.success(dept);
    }

    @GetMapping("/depts/{id}")
    public Result findById(@PathVariable("id") Integer id)
    {
        log.info("查询部门:{}",id);
        Dept res =deptService.FindbyId(id);
        return Result.success(res);
    }
    @Log
    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept)
    {
        log.info("修改部门 {}",dept);
        deptService.update(dept);
        return Result.success();
    }

}

