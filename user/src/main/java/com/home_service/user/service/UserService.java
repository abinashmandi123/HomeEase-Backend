package com.home_service.user.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.home_service.user.model.LoginRequest;
import com.home_service.user.model.Role;
import com.home_service.user.model.ServiceProvider;
import com.home_service.user.model.User;
import com.home_service.user.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	UserRepository userRepository;
	
	public User save(User user) {
		
		return userRepository.save(user);
	}

	public User login(LoginRequest request) {
		String email=request.getEmail();
		String password=request.getPassword();
		
		User user=userRepository.findByEmail(email);
		
		return user;
		
	}

	public List<User> findAll() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}

	public List<User> findOnlyUser() {
		// TODO Auto-generated method stub
		return userRepository.findByRole(Role.USER);
		
//		return users.stream().filter(user->user.getRole()==Role.USER).collect(Collectors.toList());
	}
}
