package com.example.victim;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello, world!";
    }
    
    // Метод для сценария №4 (покрытие кода)
    public String untestedMethod() {
        return "Nobody tests me";
    }
}