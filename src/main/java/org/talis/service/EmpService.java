package org.talis.service;

import org.talis.pojo.Emp;
import org.talis.pojo.EmpQueryParam;
import org.talis.pojo.LoginInfo;
import org.talis.pojo.PageResult;

import java.util.List;

public interface EmpService {
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    void save(Emp emp);

    void delete(List<Integer> ids);

    Emp getById(Integer id);

    void update(Emp emp);

    List<Emp> findMaster();

    LoginInfo login(Emp emp);
}
