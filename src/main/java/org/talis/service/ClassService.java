package org.talis.service;

import org.talis.pojo.ClassPageResult;
import org.talis.pojo.ClassQueryParam;
import org.talis.pojo.Clazz;

import java.util.List;

public interface ClassService {
    ClassPageResult<Clazz> findAll(ClassQueryParam classQueryParam);

    void delete(Integer id);

    void add(Clazz clazz);

    Clazz findById(Integer id);

    void update(Clazz clazz);

    List<Clazz> findAllin();
}
