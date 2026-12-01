package com.example.victim;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello, CI!";
    }
    
    // Метод для сценария №4 (покрытие кода)
    public String untestedMethod() {
        return "Nobody tests me";
    }
}