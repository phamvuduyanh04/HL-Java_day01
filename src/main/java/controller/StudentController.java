package com.k22cnt.pvda.day01.controller;

import com.k22cnt.tvc.day01.entity.Student;
import com.k22cnt.tvc.day01.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/student-list")
    public List<Student> getAllStudents() {
        return  studentService.getStudents();
    }
}
