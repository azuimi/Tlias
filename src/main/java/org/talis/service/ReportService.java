package org.talis.service;

import org.talis.pojo.ClassOption;
import org.talis.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {
    JobOption getEmpJobData();

    List<Map<String, Object>> getEmpGenderData();

    List<Map<String, Object>> getStudentDegreeData();

    ClassOption getStudentCountData();
}
