package com.nithish.SpringSecurity.controller;


import com.nithish.SpringSecurity.model.User;
import com.nithish.SpringSecurity.service.UserService_1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService_1 userService1;

    @PostMapping("/register")
    public User adduser(@RequestBody User user) {
        return userService1.add(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        return userService1.verify(user);
    }

}
