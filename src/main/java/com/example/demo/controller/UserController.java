package com.example.demo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class UserController {

	UserService userServ;
	
	public UserController(UserService userServ) {
		this.userServ = userServ;
	}
	
	@PostMapping("/auth/login")
	public Map<String, String> login(@RequestBody Map<String, String> request) {
		String username = request.get("username");
		String password = request.get("password");
		User authenticatedUser = userServ.authenticate(username, password);
		
		Map<String, String> response = new HashMap<>();
		response.put("username", authenticatedUser.getUsername());
		response.put("successMessage", "Login successfull!");
		
		return response;
		
	}
	
}
