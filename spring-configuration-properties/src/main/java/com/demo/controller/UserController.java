package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.dto.UserRequest;
import com.demo.exception.CustomException;
import com.demo.validation.PasswordValidator;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

	@PostMapping("/register")
	public String registerUser(@Valid @RequestBody UserRequest request) {
     
		return "User registered successfully!";
	}
}
