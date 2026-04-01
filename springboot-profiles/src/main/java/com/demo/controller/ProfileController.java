package com.demo.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.config.ProfileConfig;

@RestController
public class ProfileController {

	@Value("${spring.application.name}")
	private String appName;

	@Autowired(required = false)
	private ProfileConfig devBean;

	@Autowired
	private ApplicationContext context;

	@GetMapping("/profile")
	public String getProfile() {
		System.out.println("App Name: " + appName);
		return "Running in: " + appName;
	}

	@GetMapping("/check")
	public String checkBean() {
		boolean exists = context.containsBean("devBean");
		return exists ? "Dev Bean Loaded" : "Dev Bean NOT Loaded";
	}
}
