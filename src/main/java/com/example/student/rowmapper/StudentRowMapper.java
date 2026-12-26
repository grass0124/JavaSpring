package com.example.student.rowmapper;

import com.example.student.model.StudentModel;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentRowMapper implements RowMapper<StudentModel> {
    @Override
    public StudentModel mapRow(ResultSet rs, int rowNum) throws SQLException {
        StudentModel student = new StudentModel();
        student.setStudentId(rs.getInt("student_id"));
        student.setStudentName(rs.getString("student_name"));
        student.setCreatedDate(rs.getTimestamp("created_date"));
        student.setLastModifiedDate(rs.getTimestamp("last_modified_date"));
        return student;
    }
}
