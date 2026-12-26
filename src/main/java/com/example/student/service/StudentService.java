package com.example.student.service;

import com.example.student.dto.StudentDto;
import com.example.student.model.History;
import com.example.student.model.StudentModel;
import com.example.student.model.StudentRequest;

import java.util.List;

public interface StudentService {
    StudentModel getByName(String studentName);
    StudentModel getById(Integer studentId);
    List<StudentDto> getAll();
    Integer create(StudentRequest studentRequest);
    void update(Integer studentId,StudentRequest studentRequest);
    void delete(Integer studentId);
    void addHistory(Integer studentId, History row);
}
