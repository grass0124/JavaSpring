package com.example.student.dao;

import com.example.student.model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<StudentModel,Long> {
    @Query("SELECT s FROM StudentModel s WHERE s.studentName = :studentName")
    List<StudentModel> findByStudentName(@Param("studentName") String name);
}
