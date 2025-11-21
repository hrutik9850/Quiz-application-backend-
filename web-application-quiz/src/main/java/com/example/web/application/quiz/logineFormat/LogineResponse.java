package com.example.web.application.quiz.logineFormat;

import lombok.AllArgsConstructor;
import lombok.Data;


public class LogineResponse {
    private String message;
    private boolean success;
    private Object user;
	public LogineResponse(String message, boolean success, Object user) {
		super();
		this.message = message;
		this.success = success;
		this.user = user;
	}
	public Object getUser() {
		return user;
	}
	public void setUser(Object user) {
		this.user = user;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	
}