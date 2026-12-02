package com.dev.studentcurd.Controller;

import com.dev.studentcurd.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    StudentService studentService;

    @GetMapping("students")
    public <Student> List<Student> getStudents(){
        return studentService.getStudents();
    }

    @GetMapping("students/{id}")
    public <Student> Student getStudents(@PathVariable ("id") int id){
        return (Student) StudentService.getStudents();
    }
}


