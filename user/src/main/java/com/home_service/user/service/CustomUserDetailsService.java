package com.home_service.user.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.home_service.user.model.MyUserDetails;
import com.home_service.user.model.User;
import com.home_service.user.repository.UserRepository;

@Configuration
public class CustomUserDetailsService implements UserDetailsService{

	
	@Autowired
	UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		User user=userRepository.findByUsername(username);
		if(user==null) {
			throw new RuntimeException("User not found");
		}
             
		
		return new MyUserDetails(user);
	}

	
}
