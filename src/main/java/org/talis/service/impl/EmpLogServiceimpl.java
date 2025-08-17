package org.talis.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.talis.mapper.EmpLogMapper;
import org.talis.pojo.EmpLog;
import org.talis.service.EmpLogService;
@Service
public class EmpLogServiceimpl implements EmpLogService {
    @Autowired
    private EmpLogMapper empLogMapper;
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void insert(EmpLog empLog) {
        empLogMapper.insert(empLog);
    }
}
