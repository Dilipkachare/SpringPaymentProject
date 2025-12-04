package com.example.demo;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/hello")
    public String hello() {
        return "Welcome Dilip! Your API is working 🚀";
    }

    @PostMapping("/message")
    public String message(@RequestBody String msg) {
        return "Server received your message: " + msg;
    }
}
