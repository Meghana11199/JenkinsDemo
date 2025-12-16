package org.example.jenkinsdemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @GetMapping(value="/greeting")
    public String hello() {
        return "Welcome to Spring Boot Jenkins Demo...";
    }

    @GetMapping(value="/company")
    public String company() {
        return "Company is Virtusa...";
    }

    @GetMapping(value="/trainer")
    public String trainer() {
        return "Trainer is Prasanna...Batch 3...";
    }
}
