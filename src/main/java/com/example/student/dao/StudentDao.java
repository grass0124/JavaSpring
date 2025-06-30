package com.example.student.dao;

import com.example.student.model.StudentModel;
import com.example.student.model.StudentRequest;

public interface StudentDao {
    StudentModel getById(Integer studentId);
    Integer create(StudentRequest studentRequest);
    void update(Integer studentId,StudentRequest studentRequest);
    void delete(Integer studentId);
}
