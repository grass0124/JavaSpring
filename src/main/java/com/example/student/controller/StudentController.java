package com.example.student.controller;

import com.example.student.dto.StudentDto;
import com.example.student.model.History;
import com.example.student.model.StudentModel;
import com.example.student.model.StudentRequest;
import com.example.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins="http://localhost:5173")
@RestController
public class StudentController {
    @Autowired
    @Qualifier("studentServiceImpl")
    private StudentService studentService;
    @GetMapping("/students/{studentId}")
    //@RequestParam，@PathVariable類似，代表前端傳入參數
    public ResponseEntity<StudentModel> getById(@PathVariable Integer studentId){

        StudentModel model = studentService.getById(studentId);

        if(model != null){
            return ResponseEntity.status(HttpStatus.OK).body(model);
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @GetMapping("/students/name/{studentName}")
    public ResponseEntity<StudentModel> getByName(@PathVariable String studentName){

        StudentModel model = studentService.getByName(studentName);

        if(model != null){
            return ResponseEntity.status(HttpStatus.OK).body(model);
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

    }
    @GetMapping("/students/all")
    public ResponseEntity <List<StudentDto>> getAll(){

        List<StudentDto> listR = studentService.getAll();

        if(listR != null){
            return ResponseEntity.status(HttpStatus.OK).body(listR);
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

    @GetMapping("/students/test")
    public ResponseEntity<String> test1(){
        Integer id = 1;
        History row = new History();
        row.setProductName("testProduct");
        row.setQuantity(2);
        row.setStudentModel(studentService.getById(id));
        studentService.addHistory(id,row);
        return ResponseEntity.status(HttpStatus.OK).body("test1");
    }

}
