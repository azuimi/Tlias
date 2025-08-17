package org.talis.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.talis.pojo.ClassOption;
import org.talis.pojo.JobOption;
import org.talis.pojo.Result;
import org.talis.service.ReportService;

import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/report")
@RestController
public class ReportController {
    @Autowired
    private ReportService reportService;
    @GetMapping("/empJobData")
    public Result getEmpJobData(){
        log.info("getEmpJobData 获取统计信息");
        JobOption jobOption=reportService.getEmpJobData();
        return Result.success(jobOption);
    }

    @GetMapping("/empGenderData")
    public Result getEmpGenderData(){
        log.info("员工性别统计");
        List<Map<String,Object>> genderlist=reportService.getEmpGenderData();
        return Result.success(genderlist);
    }

    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData(){
        log.info("学历信息统计");
        List<Map<String,Object>> degreelist=reportService.getStudentDegreeData();
        return Result.success(degreelist);
    }

    @GetMapping("/studentCountData")
    public Result getStudentCountData(){
        log.info("班级人数统计");
        ClassOption classOption=reportService.getStudentCountData();
        return Result.success(classOption);
    }


}
