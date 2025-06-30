package com.example.student.service;

import com.example.student.model.StudentModel;
import com.example.student.model.StudentRequest;

public interface StudentService {
    StudentModel getById(Integer studentId);
    Integer create(StudentRequest studentRequest);
    void update(Integer studentId,StudentRequest studentRequest);
    void delete(Integer studentId);
}
