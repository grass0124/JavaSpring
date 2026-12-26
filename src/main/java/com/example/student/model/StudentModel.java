package com.example.student.model;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "student")
public class StudentModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer studentId;
    @Column(name = "student_name")
    private String studentName;
    @Column(name = "created_date")
    private Date createdDate;
    @Column(name = "last_modified_date")
    private Date lastModifiedDate;

    @OneToMany(mappedBy = "studentModel",cascade = CascadeType.ALL)
    private List<History> history;

    public void setStudentId(Integer student_id) {
        this.studentId = student_id;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentName(String student_name) {
        this.studentName = student_name;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setCreatedDate(Date created_date) {
        this.createdDate = created_date;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setLastModifiedDate(Date last_modified_date) {
        this.lastModifiedDate = last_modified_date;
    }

    public Date getLastModifiedDate() {
        return lastModifiedDate;
    }

    public List<History> getHistory() {
        return history;
    }

    public void setHistory(List<History> history) {
        this.history = history;
    }
}
