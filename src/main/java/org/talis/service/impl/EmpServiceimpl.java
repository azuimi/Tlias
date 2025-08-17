package org.talis.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.talis.mapper.EmpExprMapper;
import org.talis.mapper.EmpMapper;
import org.talis.pojo.*;
import org.talis.service.EmpLogService;
import org.talis.service.EmpService;
import org.talis.utils.JwtUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceimpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;

    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        Long total=empMapper.count();
        empQueryParam.setStart((empQueryParam.getPage()-1)*empQueryParam.getPageSize());
        List<Emp> rows=empMapper.findAll(empQueryParam);
        return new PageResult<Emp>(total,rows);
    }
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void save(Emp emp) {
        try {
            //1.保存员工信息
            emp.setUpdateTime(LocalDateTime.now());
            emp.setCreateTime(LocalDateTime.now());
            empMapper.insert(emp);

            //2.添加员工经历信息
            List<EmpExpr> exprList=emp.getExprList();
            if(!CollectionUtils.isEmpty(exprList)){
                for(EmpExpr expr:exprList){
                    expr.setEmpId(emp.getId());
                }
                empExprMapper.insertBatch(exprList);
            }
        } finally {
            //记录操作日志
            EmpLog empLog = new EmpLog(null,LocalDateTime.now(),"新增员工:"+emp);
            empLogService.insert(empLog);

        }


    }
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<Integer> ids) {
    //1.删除员工信息
        empMapper.deleteByIds(ids);
    //2.删除员工工作经历信息
        empExprMapper.deleteByEmpIds(ids);
    }

    //根据id获取到员工的基本信息和工作经历信息
    @Override
    public Emp getById(Integer id) {
        return empMapper.getById(id);

    }

    //修改员工信息和工作经历信息
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void update(Emp emp) {
        //根据id修改员工工作信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
        //删除工作经历
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));
        //新增工作经历
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(expr->expr.setEmpId(emp.getId()));
            empExprMapper.insertBatch(exprList);
        }

    }

    @Override
    public List<Emp> findMaster() {
        return empMapper.findMaster();
    }

    @Override
    public LoginInfo login(Emp emp) {
       Emp e= empMapper.SelectUsernameAndPassword(emp);
       if(e!=null) {
           Map<String, Object> claims = new HashMap<>();
           claims.put("id", e.getId());
           claims.put("username", e.getUsername());
           String token = JwtUtils.generateToken(claims);
           return new LoginInfo(e.getId(), e.getUsername(), e.getName(), token);
       }
       return null;
    }
}
