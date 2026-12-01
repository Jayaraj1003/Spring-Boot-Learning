package com.dev.springbootarchitecture.Service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {
    public HelloService() {
        System.out.println("HelloService Constructor Called");
    }
        public String greet(){
            return "Hello World";

    }
}
