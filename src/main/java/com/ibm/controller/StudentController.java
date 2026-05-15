package com.ibm.controller;

import com.ibm.dao.StudentDAO;
import com.ibm.entity.Student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

	@Autowired
    private StudentDAO dao;
    @GetMapping("/")
    public String home() {
        return "form";
    }

    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("student", new Student());
        return "studentForm";
    }

    @PostMapping("/saveStudent")
    public String submit(@ModelAttribute("student") Student student, Model model) {

        boolean error = false;

        if (student.getId() == null || student.getId() <= 0) {
            model.addAttribute("idError", "Invalid ID");
            error = true;
        }
        if (student.getName() == null || student.getName().isEmpty()) {
            model.addAttribute("nameError", "Name required");
            error = true;
        }
        if (student.getCourse() == null || student.getCourse().isEmpty()) {
            model.addAttribute("courseError", "Course required");
            error = true;
        }

        if (error) return "form";

        dao.save(student);
        return "success";
    }
}