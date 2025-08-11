package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ErrorController {

    @GetMapping("/cause-error")
    public String causeError() {
        throw new RuntimeException("Something went wrong!");
    }
}
