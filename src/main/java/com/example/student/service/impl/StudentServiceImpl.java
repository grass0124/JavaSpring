package com.example.student.service.impl;

import com.example.student.dao.StudentDao;
import com.example.student.dao.StudentRepository;
import com.example.student.dto.StudentDto;
import com.example.student.model.History;
import com.example.student.model.StudentModel;
import com.example.student.model.StudentRequest;
import com.example.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Component
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentDao dao;
    @Autowired
    private StudentRepository studentRepository;
    @Override
    public StudentModel getByName(String studentName){
        return studentRepository.findByStudentName(studentName).get(0);
    }
    @Override
    public StudentModel getById(Integer studentId) {
        Optional<StudentModel> opt = studentRepository.findById(studentId.longValue());
        return opt.orElseThrow(() -> new RuntimeException("User not found with id"));
    }
    @Override
    public List<StudentDto> getAll(){
        List<StudentModel> studentModel = studentRepository.findAll();
        List<StudentDto> studentDtoList = new ArrayList<>();

        studentModel.forEach((e) -> {
            StudentDto studentDto = new StudentDto();
            studentDto.setStudentDto(e);
            studentDtoList.add(studentDto);
        });
        return studentDtoList;
    }
    @Override
    public Integer create(StudentRequest studentRequest) {
        String name = studentRequest.getStudentName();
        Date now = new Date();
        StudentModel studentModel = new StudentModel();
        studentModel.setStudentName(name);
        studentModel.setCreatedDate(now);
        studentModel.setLastModifiedDate(now);
        studentRepository.save(studentModel);
        return this.getByName(name).getStudentId();
    }

    @Override
    public void update(Integer studentId, StudentRequest studentRequest) {
        String name = studentRequest.getStudentName();
        Date now = new Date();
        StudentModel studentModel = this.getById(studentId);
        studentModel.setStudentName(name);
        studentModel.setLastModifiedDate(now);
        studentRepository.save(studentModel);
    }

    @Override
    public void delete(Integer studentId) {
        StudentModel studentModel = this.getById(studentId);
        studentRepository.delete(studentModel);
    }

    @Override
    public void addHistory(Integer studentId, History row){
        StudentModel studentModel = this.getById(studentId);
        List<History> history = studentModel.getHistory();
        history.add(row);
        studentModel.setHistory(history);
        studentRepository.save(studentModel);
    }
}
