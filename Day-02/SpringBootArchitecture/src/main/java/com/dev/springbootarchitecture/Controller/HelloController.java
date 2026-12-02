package com.dev.springbootarchitecture.Controller;

import com.dev.springbootarchitecture.Service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    public HelloController() {
        System.out.println("HelloController Constructor Called");
    }
    @Autowired
    HelloService service;

    @GetMapping("/")
    public String greeting() {
        return service.greet();
    }
}
