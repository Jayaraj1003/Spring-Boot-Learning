package com.studentmanagement.hello_world;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.sql.SQLOutput;

@SpringBootApplication
public class HelloWorldApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(HelloWorldApplication.class, args);
        Student student = (Student) context.getBean("student");
        student.show();
// --------------------bean scope--------------------------------------------------------------------------------------
        Student student1 = (Student) context.getBean("student");
        student.age =25;
        student1.show();
        System.out.println(student.age + " : " + student1.age);

// --------------------Autowire scope--------------------------------------------------------------------------------------
        student.writeExam();
    }

}
