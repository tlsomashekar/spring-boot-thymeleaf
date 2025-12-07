package com.java.spring.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Redirect root/home to the students dashboard
    @GetMapping("/")
    public String home() {
        return "redirect:/students/dashboard";
    }
}
