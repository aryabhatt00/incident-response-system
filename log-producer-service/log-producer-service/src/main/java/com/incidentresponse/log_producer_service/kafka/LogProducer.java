package com.incidentresponse.log_producer_service.kafka;


import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.incidentresponse.log_producer_service.model.LogEvent;

@Component
public class LogProducer {
    
    private final KafkaTemplate<String,LogEvent> kafkaTemplate;

    public LogProducer(KafkaTemplate<String, LogEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendLog(LogEvent logEvent){
        kafkaTemplate.send("logs.application", logEvent);
    }
}
