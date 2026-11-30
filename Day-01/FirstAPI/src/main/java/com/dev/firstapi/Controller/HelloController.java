package com.dev.firstapi.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/")
    public String greet(){
        return "Hello World!";
    }

    @GetMapping("About us")
    public String about(){
        return "About Us\n" +
                "\n" +
                "At BrightPath Solutions, we believe in turning ideas into impactful realities. Founded with a passion for innovation and a commitment to excellence, we specialize in delivering creative, reliable, and sustainable solutions that help our clients thrive in a fast-changing world.\n" +
                "\n" +
                "Our journey began with a simple vision: to make technology and design work seamlessly for people. Today, we’re proud to serve a diverse range of industries, offering services that blend expertise, creativity, and genuine care for our customers’ success.\n" +
                "\n" +
                "What sets us apart is our people. Our team is a vibrant mix of thinkers, creators, and problem-solvers who share a common goal—helping you achieve yours. We value transparency, collaboration, and integrity, ensuring every project is handled with dedication and precision.\n" +
                "\n" +
                "Whether you’re a startup with big dreams or an established business seeking fresh perspectives, we’re here to walk alongside you, every step of the way.\n" +
                "\n" +
                "Our Promise:\n" +
                "\n" +
                "Quality you can trust\n" +
                "Innovation that inspires\n" +
                "Support that never stops\n" +
                "Let’s create something extraordinary together.";
    }
}
