package com.studentmanagement.hello_world;

import org.springframework.stereotype.Component;

@Component
public class Pen {
    public Pen() {
        System.out.println("pen is created");
    }
    public void write() {
        System.out.println("Autowire - writings using pen");
    }
}
