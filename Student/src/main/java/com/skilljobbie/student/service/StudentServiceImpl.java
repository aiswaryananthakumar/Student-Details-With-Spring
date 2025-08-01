package com.skilljobbie.student.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skilljobbie.student.DAO.StudentDAO;
import com.skilljobbie.student.StudentBO.StudentBO;

@Service
public class StudentServiceImpl implements StudentService {
	
	@Autowired
    private StudentDAO studentDAO;

    @Override
    public void create(StudentBO student) {
        studentDAO.create(student);
    }

}
