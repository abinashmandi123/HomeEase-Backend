package com.home_service.user.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.home_service.user.model.Role;
import com.home_service.user.model.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long>{

	User findByEmail(String email);
	
	User findByUsername(String username);
	
	List<User> findByRoles(Role role);
}
