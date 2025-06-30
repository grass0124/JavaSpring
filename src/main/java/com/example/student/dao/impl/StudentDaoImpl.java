package com.example.student.dao.impl;

import com.example.student.dao.StudentDao;
import com.example.student.model.StudentModel;
import com.example.student.model.StudentRequest;
import com.example.student.rowmapper.StudentRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Component
public class StudentDaoImpl implements StudentDao {
    @Autowired
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    @Override
    public StudentModel getById(Integer studentId) {
        String sql = "SELECT student_id,student_name,created_date,last_modified_date FROM student "+
                     "WHERE student_id = :student";

        Map<String,Object> map = new HashMap<>();

        map.put("student", studentId);

        StudentRowMapper rowMapper = new StudentRowMapper();

        List<StudentModel> listM = namedParameterJdbcTemplate.query(sql,map,rowMapper);

        if(listM.size() > 0){
            return listM.get(0);
        }else{
            return null;
        }
    }

    @Override
    public Integer create(StudentRequest studentRequest) {
        String sql = "INSERT INTO student(student_name,created_date,last_modified_date) "+
                    "VALUES(:student_name,:created_date,:last_modified_date)";

        Map<String,Object> map = new HashMap<>();
        map.put("student_name",studentRequest.getStudent_name());

        Date now =new Date();
        map.put("created_date",now);
        map.put("last_modified_date",now);

        KeyHolder keyHolder = new GeneratedKeyHolder();

        namedParameterJdbcTemplate.update(sql,new MapSqlParameterSource(map),keyHolder);

        int key = keyHolder.getKey().intValue();

        return key;
    }

    @Override
    public void update(Integer studentId, StudentRequest studentRequest) {
        String sql = "UPDATE student SET student_name = :student_name,last_modified_date = :last_modified_date "+
                    "WHERE student_id = :student_id";

        Map<String,Object> map = new HashMap<>();

        map.put("student_name",studentRequest.getStudent_name());

        Date now = new Date();
        map.put("last_modified_date",now);

        map.put("student_id",studentId);

        namedParameterJdbcTemplate.update(sql,map);
    }

    @Override
    public void delete(Integer studentId) {
        String sql = "DELETE FROM student WHERE student_id = :student";

        Map<String,Object> map = new HashMap<>();

        map.put("student", studentId);

        namedParameterJdbcTemplate.update(sql,map);
    }
}
