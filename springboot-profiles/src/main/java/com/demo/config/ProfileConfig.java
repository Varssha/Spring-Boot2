package com.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import jakarta.annotation.PostConstruct;

@Configuration
public class ProfileConfig {

    @Bean
    @Profile("dev")
    public String devBean() {
        System.out.println(" Dev Bean Loaded.............!");
        return "Dev Bean";
    }
    @PostConstruct
     public void init() {
		System.out.println("ProfileConfig Initialized");
	}
}
