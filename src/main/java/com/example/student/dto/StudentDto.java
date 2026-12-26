package com.example.student.dto;

import com.example.student.model.History;
import com.example.student.model.StudentModel;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class StudentDto {
    private Integer studentId;
    private String studentName;
    private Date createdDate;
    private Date lastModifiedDate;

    private List<HistoryDto> history;

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public void setLastModifiedDate(Date lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public void setHistory(List<HistoryDto> history) {
        this.history = history;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public Date getLastModifiedDate() {
        return lastModifiedDate;
    }

    public List<HistoryDto> getHistory() {
        return history;
    }

    public void setStudentDto(StudentModel student){

        setStudentId(student.getStudentId());
        setStudentName(student.getStudentName());
        setCreatedDate(student.getCreatedDate());
        setLastModifiedDate(student.getLastModifiedDate());

        this.history = new ArrayList<>();


        List<History> history = student.getHistory();
        history.forEach((e) -> {
            HistoryDto row = new HistoryDto();
            row.setProductName(e.getProductName());
            row.setQuantity(e.getQuantity());
            this.history.add(row);
        });
    }
}
