package com.home_service.user.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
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
import com.home_service.user.utils.JwtUtil;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	UserService userService;
	
	@Autowired
    private JwtUtil jwtUtil;
	
	@Autowired 
	AuthenticationManager authenticationManager;
	
	@PostMapping("/register")
	public ResponseEntity<String> registerUser(@RequestBody User user) {
		userService.save(user);
		return ResponseEntity.ok("You are registered successfully");
	}
	
	
	@PostMapping("/login")
	public ResponseEntity<Map<String, String>> login(@RequestBody LoginRequest request) {
		 try {
	            Authentication auth = authenticationManager.authenticate(
	                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
	            );

	            // if authentication successful
	            String token = jwtUtil.generateToken(request.getUsername());
	            return ResponseEntity.ok(Map.of("token", token));
	        } catch (BadCredentialsException ex) {
	            return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
	        }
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
