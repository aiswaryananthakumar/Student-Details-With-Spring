package com.skilljobbie.student.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.skilljobbie.student.StudentBO.StudentBO;
import com.skilljobbie.student.service.StudentService;

@Controller
public class StudentController {
	
	@Autowired
    private StudentService studentService;
	
	List<StudentBO> list = new ArrayList<>();

    @GetMapping("/")
    public String create(Model model) {
        model.addAttribute("student", new StudentBO());
        return "createform"; 
    }

    @PostMapping("/createform")
    public String createStudent(@ModelAttribute("student") StudentBO student, Model model) {
    	studentService.create(student);
        model.addAttribute("student", student);      
        return "success";
    }
}
