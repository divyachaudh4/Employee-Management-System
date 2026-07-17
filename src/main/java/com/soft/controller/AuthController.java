package com.soft.controller;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.soft.dto.LoginRequest;
import com.soft.dto.RegisterRequest;
import com.soft.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
        @Autowired
	    private UserService userservice;

	    @PostMapping("/register")
	    public String register(@Valid @RequestBody RegisterRequest request) {

	        return userservice.register(request);
	    }

	    @PostMapping("/login")
	    public String login(@Valid @RequestBody LoginRequest request) {

	        return userservice.login(request);
	    }
	
}
