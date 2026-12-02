package com.dev.datajpa.Service;

import com.dev.datajpa.Entity.Student;
import com.dev.datajpa.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public void addStudent(Student student) {
        studentRepo.save(student);
    }

    public Student getStudentByRno(int rno) {
        return studentRepo.findById(rno).orElse( new Student());
    }

    public void updateStudent(int rno, Student student) {

        Student existingStudent = studentRepo.findById(rno)
                .orElseThrow(() ->
                        new RuntimeException("Student not found: " + rno));

        existingStudent.setName(student.getName());
        existingStudent.setTechnology(student.getTechnology());

        studentRepo.save(existingStudent);
    }
    public void deleteStudentByRno(int rno) {
        studentRepo.deleteById(rno);

    }

    public void clearStudents() {
        studentRepo.deleteAll();

    }

}
