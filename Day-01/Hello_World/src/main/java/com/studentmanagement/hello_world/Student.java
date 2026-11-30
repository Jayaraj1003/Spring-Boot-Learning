package com.studentmanagement.hello_world;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Student {
    @Autowired  // Constructor Injection
    public Student(Pen pen) {
        this.pen = pen;
    }

    int age;
    @Autowired  // Setter Injection
    public void setPen(Pen pen) {
        System.out.println("Pen Setter is calling");
        this.pen = pen;
    }

    @Autowired  // Field Injection
    private Pen pen;

    void show(){
        System.out.println("Hello World");
    }
    void writeExam(){
        pen.write();
    }

}
