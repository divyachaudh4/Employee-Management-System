package com.soft.service;

import com.soft.dto.LoginRequest;
import com.soft.dto.RegisterRequest;
import com.soft.entity.User;
import com.soft.repository.UserRepository;
import com.soft.security.JwtService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtService jwtservice;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Override
	public String register(RegisterRequest request) {
		if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        User user = new User();

        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");

        userRepository.save(user);

        return "User Registered Successfully";
    }
	

	@Override
	public String login(LoginRequest request) {
		authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()));

        return jwtservice.generateToken(request.getUsername());
    }
		
	}


