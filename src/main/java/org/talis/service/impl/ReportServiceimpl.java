package org.talis.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.talis.mapper.EmpMapper;
import org.talis.mapper.StudentMapper;
import org.talis.pojo.ClassOption;
import org.talis.pojo.JobOption;
import org.talis.service.ReportService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceimpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;
    @Override
    public JobOption getEmpJobData() {
     List<Map<String,Object>> list =  empMapper.getEmpJobData();
     List<Object> joblist = list.stream().map(dataMap ->dataMap.get("pos")).toList();
     List<Object> datalist = list.stream().map(dataMap ->dataMap.get("num")).toList();
     return new JobOption(joblist,datalist);
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.getEmpGenderData();
    }

    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        return studentMapper.getStudentDegreeData();
    }

    @Override
    public ClassOption getStudentCountData() {
        List<Map<String,Object>> list=studentMapper.getStudentCountData();
        List<Object> classlist = list.stream().map(dataMap ->dataMap.get("class")).toList();
        List<Object> datalist = list.stream().map(dataMap ->dataMap.get("num")).toList();
        return new ClassOption(classlist,datalist);
    }
}
