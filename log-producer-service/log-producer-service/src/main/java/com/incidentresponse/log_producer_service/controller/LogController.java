package com.incidentresponse.log_producer_service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.incidentresponse.log_producer_service.service.LogGeneratorService;

@RestController
@RequestMapping("/logs")
public class LogController {
	
	private final LogGeneratorService logGeneratorService;
	
	public LogController(LogGeneratorService logGeneratorService) {
		this.logGeneratorService = logGeneratorService;
	}
	
	@PostMapping("/generate")
	public String generateLog() {
		logGeneratorService.generateLog();
		return "Log sent to Kafka";
	}

	
}
