package com.saad.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/about")
    public String about() {
        return "Welcome to Employee Management System";
    }

    @GetMapping("/contact")
    public String contact() {
        return "Contact Us";
    }

}
