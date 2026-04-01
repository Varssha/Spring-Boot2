package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.config.PaymentProperties;

@RestController
@RequestMapping("/payment")
public class PaymentController {
	    @Autowired
	    private PaymentProperties paymentProperties;

	    @GetMapping
	    public String getPaymentConfig() {
	        return "Enabled: " + paymentProperties.isEnabled() +
	                ", Max Attempts: " + paymentProperties.getRetry().getMaxAttempts() +
	                ", Delay: " + paymentProperties.getRetry().getBackoff().getDelay() +
	                ", Multiplier: " + paymentProperties.getRetry().getBackoff().getMultiplier() +
	                ", API Key: " + paymentProperties.getSecurity().getApiKey() +
	                ", HMAC Enabled: " + paymentProperties.getSecurity().getHmac().isEnabled() +
	                ", Algorithm: " + paymentProperties.getSecurity().getHmac().getAlgorithm();
	    }
	}

