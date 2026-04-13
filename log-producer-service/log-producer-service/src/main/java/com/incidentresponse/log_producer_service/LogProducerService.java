package com.incidentresponse.log_producer_service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.incidentresponse.log_producer_service.kafka.LogProducer;
import com.incidentresponse.log_producer_service.model.LogEvent;

@SpringBootApplication
public class LogProducerService {

	public static void main(String[] args) {
		SpringApplication.run(LogProducerService.class, args);
	}
	@Bean
public CommandLineRunner testKafka(LogProducer logProducer) {
    return args -> {
        LogEvent log = new LogEvent(
                "payment-service",
                "ERROR",
                "Database connection timeout",
                "2024-06-01T12:00:00Z"
        );

        logProducer.sendLog(log);

        System.out.println("Test log sent to Kafka");
    };
	
}


}
