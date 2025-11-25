package com.home_service.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.home_service.user.model.LoginRequest;
import com.home_service.user.model.ServiceProvider;
import com.home_service.user.model.User;
import com.home_service.user.service.UserService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	UserService userService;
	
	@PostMapping("/register")
	public ResponseEntity<String> registerUser(@RequestBody User user) {
		userService.save(user);
		return ResponseEntity.ok("You are registered successfully");
	}
	
	
	@PostMapping("/login")
	public ResponseEntity<User> login(@RequestBody LoginRequest request) {
		User msg=userService.login(request);
		return ResponseEntity.ok(msg);
	}
	
	@GetMapping("/all")
	public List<User> findAll(){
		return userService.findAll();
		
	}
	
	@GetMapping("/allusers")
	public List<User> findOnlyUser(){
		return userService.findOnlyUser();
		
	}

}
