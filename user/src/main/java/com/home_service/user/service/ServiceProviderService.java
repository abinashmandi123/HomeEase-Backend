package com.home_service.user.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.home_service.user.model.ServiceProvider;
import com.home_service.user.model.User;
import com.home_service.user.repository.ServiceProviderRepository;
//import com.home_service.user.repository.UserRepository;

@Service
public class ServiceProviderService {

	@Autowired
	ServiceProviderRepository repository;
	
	
	public List<ServiceProvider> findByCity(String city){
		return repository.findByCity(city);
	}

	public ServiceProvider save(ServiceProvider serviceProvider) {
		
		return repository.save(serviceProvider);
	}

	public List<ServiceProvider> findAll() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}
}
