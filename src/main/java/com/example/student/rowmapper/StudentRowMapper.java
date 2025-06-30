package com.example.student.rowmapper;

import com.example.student.model.StudentModel;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentRowMapper implements RowMapper<StudentModel> {
    @Override
    public StudentModel mapRow(ResultSet rs, int rowNum) throws SQLException {
        StudentModel student = new StudentModel();
        student.setStudent_id(rs.getInt("student_id"));
        student.setStudent_name(rs.getString("student_name"));
        student.setCreated_date(rs.getTimestamp("created_date"));
        student.setLast_modified_date(rs.getTimestamp("last_modified_date"));
        return student;
    }
}
