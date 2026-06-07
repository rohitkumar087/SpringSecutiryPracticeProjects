 package com.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.user.config.JwtUtil;
import com.user.model.UserEntity;
import com.user.service.CustomUserDetailsService;

@RestController
public class UserController {
	
	@Autowired
	private CustomUserDetailsService service;
	
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private PasswordEncoder encoder;
	
	@Autowired
	private JwtUtil jwtUtil;

	@GetMapping("/getUsers")
	public List<UserEntity> getAllUsers(){
		return service.getAllUsers();
	}
	
	@PostMapping("/register")
	public UserEntity addUser(@RequestBody UserEntity user) {
		user.setPassword(encoder.encode(user.getPassword()));
		return service.addUser(user);
	}
	
	@PostMapping("/login")
	public String login(@RequestBody UserEntity user) {
		
	Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
	return jwtUtil.generateToken(user.getUsername());
	
//		if(authentication.isAuthenticated()) {
//			return "User Authenticated";
//		}
//		return "User Doesn't Exist!";
	}
		
	@GetMapping("/admin/data")
	public String adminData() {
		return "Hello , This is admin portal";
	}
}
	
	
