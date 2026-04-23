package com.incidentresponse.log_producer_service.service;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.incidentresponse.log_producer_service.kafka.LogProducer;
import com.incidentresponse.log_producer_service.model.LogEvent;

@Service
public class LogGeneratorService {

	private final LogProducer logProducer;
	
	public LogGeneratorService(LogProducer logProducer) {
	    this.logProducer = logProducer;
	}
	
	private final List<String> services = List.of(
			"payment-service",
			"auth-service",
			"order-service",
			"inventory-service",
			"notification-service");
	
	private final Random random = new Random();
	
	private String getRandomService() {
		int index = random.nextInt(services.size());
		return services.get(index);
	}
	
	private final List<String> levels = List.of(
			"INFO",
			"WARN",
			"ERROR");
	
	private String getRandomLevel() {
		int index = random.nextInt(levels.size());
		return levels.get(index);
	}
	
	private final Map<String, List<String>> messageMap =Map.of(
			"INFO", List.of(
					"Request processed successfully",
					"User logged in",
					"Data fetched successfully"),
			"WARN", List.of(
					"Slow response detected",
					"Retrying external API",
					"Cache miss occurred"),
			"ERROR",List.of(
					"Database connection failed",
					"Null pointer exception occurred",
					"Payment processing failed"));
	
	private String getMessageByLevel(String level) {
		List<String> message = messageMap.get(level);
		if(message==null || message.isEmpty()) {
			return "Unknown log message";
		}
		int index= random.nextInt(message.size());
		return message.get(index);
	}
	
	
	private String getCurrentTimestamp() {
		return Instant.now().toString();
	}
	
	
	public LogEvent createLogEvent() {
		String service = getRandomService();
		String level = getRandomLevel();
		String message = getMessageByLevel(level);
		String timestamp = getCurrentTimestamp();
		
		return new LogEvent(service, level, message, timestamp);
	}
	
	public void generateLog() {
		LogEvent log = createLogEvent();
		System.out.println(log);
		logProducer.sendLog(log);
		
	}
	

	
}
