package com.studentmanagement.hello_world;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Student {

    int age;

    void show(){
        System.out.println("Hello World");
    }

}
