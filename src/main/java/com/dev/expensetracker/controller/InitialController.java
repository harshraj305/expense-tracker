package com.dev.expensetracker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InitialController {

    @GetMapping("/")
    public String hello() {
        return "Server is working on port = 8080 🚀";
    }
}
