package com.skilljobbie.student.DAO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.skilljobbie.student.StudentBO.StudentBO;

@Repository
public class StudentDAOImpl implements StudentDAO {

    @Autowired
    private NamedParameterJdbcTemplate template;

    @Override
    public void create(StudentBO student) {
    	 KeyHolder keyHolder = new GeneratedKeyHolder();
         
        String sql = "INSERT INTO students (name, email, dept, gender, phone, address, dob, blood_group, nationality) "
                   + "VALUES (:name, :email, :dept, :gender, :phone, :address, :dob, :bloodGroup, :nationality)";
        template.update(sql, getSqlParamterSource(student), keyHolder);
    }

        public SqlParameterSource getSqlParamterSource(StudentBO student) {
        	MapSqlParameterSource param = new MapSqlParameterSource();
        	param.addValue("name", student.getName());
            param.addValue("email", student.getEmail());
            param.addValue("dept", student.getDept());
            param.addValue("gender", student.getGender());
            param.addValue("phone", student.getPhone());
            param.addValue("address", student.getAddress());
            param.addValue("dob", student.getDob());
            param.addValue("bloodGroup", student.getBloodGroup());
            param.addValue("nationality", student.getNationality()); 
            return param;
        }
       
    }

	