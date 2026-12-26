package com.example.student.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "purchase_history")
public class History {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer historyId;
    @Column(name = "product_name")
    private String productName;
    @Column(name = "quantity")
    private Integer quantity;

    @ManyToOne
    @JoinColumn(name = "studentModel_studentId")
    private StudentModel studentModel;

    public Integer getHistoryId() {
        return historyId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getProductName() {
        return productName;
    }

    public StudentModel getStudentModel() {
        return studentModel;
    }

    public void setHistoryId(Integer historyId) {
        this.historyId = historyId;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setStudentModel(StudentModel studentModel) {
        this.studentModel = studentModel;
    }
}
