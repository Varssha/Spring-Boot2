package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.demo.config.AppProperties;

@RestController
@RequestMapping("/app")
public class AppController {

    @Autowired
    private AppProperties appProperties;

    @GetMapping
    public String getAppDetails() {
        return "Name: " + appProperties.getName() +
                ", Version: " + appProperties.getVersion() +
                ", Timeout: " + appProperties.getTimeout() +
                ", Owner: " + appProperties.getOwner() +
                ", Env: " + appProperties.getEnvironment();
    }
}