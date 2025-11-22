package com.nithish.SpringSecurity.service;

import com.nithish.SpringSecurity.model.User;
import com.nithish.SpringSecurity.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService_1 {
    @Autowired
    private UserRepo userRepo;
    @Autowired
    AuthenticationManager authManager;
    @Autowired
    JWTService jwtService;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);


    public User add(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return userRepo.save(user);
    }


    public String verify(User user) {
        Authentication  authentication = authManager
                .authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
        if(authentication.isAuthenticated()) {
            return jwtService.genarateToken(user.getUsername());
        }
        return "fail";
    }
}