package com.home_service.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.home_service.user.model.ServiceProvider;
import com.home_service.user.service.ServiceProviderService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/serviceprovider")
public class ServiceProviderController {

	@Autowired
	ServiceProviderService providerService;
	
	@GetMapping("/all")
	public List<ServiceProvider> findAall(){
		return providerService.findAll();
		
	}
	
	
	@GetMapping("/{city}")
	public List<ServiceProvider> findByCity(@PathVariable String City){
		return providerService.findByCity(City);
		
	}
	
	@PostMapping("/register")
	public ResponseEntity<String> addProviders(@RequestBody ServiceProvider serviceProvider) {
		ServiceProvider savedProvider = providerService.save(serviceProvider);
        return ResponseEntity.ok("You are Registered successfully");
	}
	
	
}
