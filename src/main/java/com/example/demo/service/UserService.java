package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

	UserRepository userRepo;
	
	public UserService(UserRepository userRepo) {
		this.userRepo = userRepo;
	}
	
	public User authenticate(String username, String password) {
		User user = userRepo.findByUsername(username).orElse(null);
		
		if(user == null) {
			throw new RuntimeException("User not Founds");
		}
		
		if(!user.getPassword().equals(password)) {
			throw new RuntimeException("Invalid Credential!");
		}
		
		return user;
	}
}
