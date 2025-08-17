package org.talis.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.talis.mapper.DeptMapper;
import org.talis.pojo.Dept;
import org.talis.service.DeptService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceimpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;
    @Override
    public List<Dept> findAll() {
      return deptMapper.findAll();
    }

    @Override
    public void DeletebyDept(Integer id) {
        deptMapper.DeletebyDept(id);
    }

    @Override
    public void AddDept(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.AddDept(dept);
    }

    @Override
    public Dept FindbyId(Integer id) {
        return deptMapper.FindById(id);
    }

    @Override
    public void update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.Update(dept);
    }
}
