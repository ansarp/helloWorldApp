package com.example.helloworldApp.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/web-app")
public class HelloController {

    @GetMapping("/")
    public String helloworld()
    {
       return "Welcome to Spring Boot and RestAPI with Docker CICD and Jenkins Ansar 7406871238 automatic builed happends";
    }
}

