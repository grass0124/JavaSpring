package com.example.student.controller;

import com.example.student.model.StudentModel;
import com.example.student.model.StudentRequest;
import com.example.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins="http://localhost:5173")
@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;
    @GetMapping("/students/{studentId}")
    public ResponseEntity<StudentModel> getById(@PathVariable Integer studentId){

        StudentModel model = studentService.getById(studentId);

        if(model != null){
            return ResponseEntity.status(HttpStatus.OK).body(model);
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @PostMapping("/students")
    public ResponseEntity<StudentModel> create(@RequestBody StudentRequest studentRequest){
        Integer studentId = studentService.create(studentRequest);

        StudentModel model = studentService.getById(studentId);

        return ResponseEntity.status(HttpStatus.OK).body(model);
    }
    @PutMapping("/students/{studentId}")
    public ResponseEntity<StudentModel> update(@PathVariable Integer studentId,
                                               @RequestBody StudentRequest studentRequest){
        StudentModel model = studentService.getById(studentId);

        if(model == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        studentService.update(studentId,studentRequest);

        StudentModel updateModel = studentService.getById(studentId);

        return ResponseEntity.status(HttpStatus.OK).body(updateModel);
    }
    @DeleteMapping("/students/{studentId}")
    public ResponseEntity<StudentModel> delete(@PathVariable Integer studentId){
        StudentModel model = studentService.getById(studentId);

        if(model != null){
            studentService.delete(studentId);
            return ResponseEntity.status(HttpStatus.OK).body(model);
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

}
