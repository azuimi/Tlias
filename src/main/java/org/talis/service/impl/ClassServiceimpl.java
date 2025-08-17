package org.talis.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.talis.mapper.ClassMapper;
import org.talis.pojo.ClassPageResult;
import org.talis.pojo.ClassQueryParam;
import org.talis.pojo.Clazz;
import org.talis.service.ClassService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClassServiceimpl implements ClassService {
    @Autowired
    private ClassMapper classMapper;
    @Override
    @Transactional(rollbackFor =  Exception.class)
    public ClassPageResult<Clazz> findAll(ClassQueryParam classQueryParam) {

        Integer total = classMapper.count();
        classQueryParam.setStart((classQueryParam.getPage()-1)*classQueryParam.getPageSize());
        List<Clazz> rows=classMapper.findAll(classQueryParam);
        LocalDate now = LocalDate.now();
        rows.forEach(row->{
            if (row.getEndDate().isBefore(now)) {row.setStatus("已结课"); }
             else if (row.getBeginDate().isBefore(now) &&  row.getEndDate().isAfter(now)) {
                row.setStatus("已开班");
            }
             else row.setStatus("开课中");
        });
        return new ClassPageResult<Clazz>(total,rows);

    }

    @Override
    public void delete(Integer id) {
        classMapper.delete(id);
    }

    @Override
    public void add(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        classMapper.add(clazz);
    }

    @Override
    public Clazz findById(Integer id) {
        Clazz row = classMapper.findById(id);
        LocalDate now = LocalDate.now();
        if (row.getEndDate().isBefore(now)) {row.setStatus("已结课"); }
        else if (row.getBeginDate().isBefore(now) &&  row.getEndDate().isAfter(now)) {
            row.setStatus("已开班");
        }
        else row.setStatus("开课中");
        return row;
    }

    @Override
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        classMapper.update(clazz);
    }

    @Override
    public List<Clazz> findAllin() {
        return classMapper.findAllin();
    }
}
