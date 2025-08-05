package com.example.di.controller;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.di.service.DiExampleService;

@PropertySource(value = "classpath:app.properties", ignoreResourceNotFound = true)
@RestController
public class MyController {
    @Value("${di.name:Vikas}")
    private String name;

    private final DiExampleService exampleService;

    MyController(@Qualifier("impl") DiExampleService diService) {
        this.exampleService = diService;
    }

    @GetMapping("/home")
    public String home() {
        System.out.println("Home");
        System.out.println(name);
        return "Home";
    }

    @GetMapping("/greetings")
    public void greetings() {
        System.out.println(name);
        this.exampleService.whatYouSayBoi();
    }

}