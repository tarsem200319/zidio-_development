package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.SubscriptionPlanDTO;

@RestController
@RequestMapping("/api/subscription")
public class SubscriptionPlanController<SubscriptionPlanService> {
	
	@Autowired
	private SubscriptionPlanService  subscriptionPlanService;
	
}
