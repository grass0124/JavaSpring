package com.example.student.dao;

import com.example.student.model.StudentModel;
import com.example.student.model.StudentRequest;

import java.util.List;

public interface StudentDao {
    StudentModel getByName(String studentName);
    StudentModel getById(Integer studentId);
    List<StudentModel> getAll();
    Integer create(String studentName);
    void update(Integer studentId,String studentName);
    void delete(Integer studentId);
}
