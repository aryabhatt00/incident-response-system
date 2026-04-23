package com.log_consumer_service.log_consumer_service.model;

public class LogEvent{
    private String servicename;
    private String level;
    private String message;
    private String timestamp;
    
    public LogEvent() {
    	
    }
    
	public LogEvent(String servicename, String level, String message, String timestamp) {
		super();
		this.servicename = servicename;
		this.level = level;
		this.message = message;
		this.timestamp = timestamp;
	}

	public String getServicename() {
		return servicename;
	}

	public void setServicename(String servicename) {
		this.servicename = servicename;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}

	
    
}