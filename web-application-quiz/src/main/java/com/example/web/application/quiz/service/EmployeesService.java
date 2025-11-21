package com.example.web.application.quiz.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.web.application.quiz.Entity.Employee;
import com.example.web.application.quiz.Entity.UserData;
import com.example.web.application.quiz.repository.EmployeeRepository;

@Service
public class EmployeesService {
	
	@Autowired 
	public EmployeeRepository repo;
	public UserData findEmaill(String email){
		
	UserData user =  repo.findByEmail(email);
		if(user != null)
		return user;
		else
			return null;
	}
}
