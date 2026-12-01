package com.dev.studentcurd.Service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class StudentService<Student> {
    List<Student> students = new ArrayList<>(
            Arrays.asList(
                    new Student(1,"Jayaraj","AI"),
                    new Student(2,"ram","Java")
            )
    );

    public Student getStdById(int id) {
        students.get(0);
        return null;
    };

    public static List<Student> getStudents(){
        return students;
    }
}
