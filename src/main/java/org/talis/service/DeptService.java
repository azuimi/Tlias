package org.talis.service;

import org.talis.pojo.Dept;

import java.util.List;

public interface DeptService {
    //查询全部数据
    List<Dept> findAll();

    void DeletebyDept(Integer id);

    void AddDept(Dept dept);

    Dept FindbyId(Integer id);

    void update(Dept dept);
}
