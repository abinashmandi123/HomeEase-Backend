package com.home_service.user.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.home_service.user.model.LoginRequest;
import com.home_service.user.model.MyUserDetails;
import com.home_service.user.model.Role;
import com.home_service.user.model.ServiceProvider;
import com.home_service.user.model.User;
import com.home_service.user.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	UserRepository userRepository;
	
	@Autowired 
	AuthenticationManager authenticationManager;
	
	public User save(User user) {
		
		return userRepository.save(user);
	}

	public User login(LoginRequest request) {
		
		Authentication auth = authenticationManager.authenticate(
		        new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
		    );
		
		MyUserDetails userDetails = (MyUserDetails) auth.getPrincipal();
		
		
		return userDetails.getUserEntity();
		
		
	}

	public List<User> findAll() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}

	public List<User> findOnlyUser() {
		// TODO Auto-generated method stub
		return userRepository.findByRoles(Role.USER);
		
//		return users.stream().filter(user->user.getRole()==Role.USER).collect(Collectors.toList());
	}
}
