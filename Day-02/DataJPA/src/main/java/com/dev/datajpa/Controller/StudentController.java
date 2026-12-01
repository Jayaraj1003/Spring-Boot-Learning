package com.dev.datajpa.Controller;

import com.dev.datajpa.Entity.Student;
import com.dev.datajpa.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping("/students")
    public List<Student> getStudents() {
        return studentService.getAllStudents();
    }
    @GetMapping("/students/{rno}")
    public Student getStudentByRno(@PathVariable("rno") int rno) {
        return studentService.getStudentByRno(rno);
    }

    @PostMapping("/students")
    public String addStudent(@RequestBody Student student) {
        studentService.addStudent(student);
        return "added...";
    }

//    @PutMapping("/students")
//    public String updateStudent(@RequestBody Student student) {
//        studentService.updateStudent(student);
//        return "updated...";
//    }

    @PutMapping("/students/{rno}")
    public String updateStudent(@PathVariable("rno") int rno, @RequestBody Student student) {
        studentService.updateStudent(rno,student);
        return "updated...";
    }

    @DeleteMapping("/students/{rno}")
    public String deleteStudentByRno(@PathVariable("rno") int rno) {
        studentService.deleteStudentByRno(rno);
        return "deleted...";
    }

    @DeleteMapping("/student/clear")
    public String clearStudent(@RequestBody Student student) {
        studentService.clearStudents();
        return "Students record cleared...";
    }
}
