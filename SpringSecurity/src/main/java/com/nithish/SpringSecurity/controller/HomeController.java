package com.nithish.SpringSecurity.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String Greet(HttpServletRequest request) {
        return "Welcome to the Spring Security Application \n" + request.getSession().getId();
    }

}
