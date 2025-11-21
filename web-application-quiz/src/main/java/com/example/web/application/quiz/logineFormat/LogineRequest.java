package com.example.web.application.quiz.logineFormat;

import lombok.Data;


public class LogineRequest {
		public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
		public String email;
		public String password;
}
