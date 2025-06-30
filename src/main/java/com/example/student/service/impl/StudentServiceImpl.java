package com.example.student.service.impl;

import com.example.student.dao.StudentDao;
import com.example.student.model.StudentModel;
import com.example.student.model.StudentRequest;
import com.example.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentDao dao;
    @Override
    public StudentModel getById(Integer studentId) {
        return dao.getById(studentId);
    }

    @Override
    public Integer create(StudentRequest studentRequest) {
        return dao.create(studentRequest);
    }

    @Override
    public void update(Integer studentId, StudentRequest studentRequest) {
        dao.update(studentId,studentRequest);
    }

    @Override
    public void delete(Integer studentId) {
        dao.delete(studentId);
    }
}
