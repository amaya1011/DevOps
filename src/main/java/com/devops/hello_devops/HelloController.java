package com.devops.hello_devops;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "Hello from DevOps! 🚀 Running on Docker!";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}