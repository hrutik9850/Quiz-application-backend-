package com.example.web.application.quiz.cantroller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.web.application.quiz.Entity.Employee;
import com.example.web.application.quiz.Entity.UserData;
import com.example.web.application.quiz.logineFormat.LogineRequest;
import com.example.web.application.quiz.logineFormat.LogineResponse;
import com.example.web.application.quiz.repository.EmployeeRepository;

import java.util.List;

@RestController

@RequestMapping("/api/userdata")
  // allow React/Angular frontend
public class EmployeeController {
	@Autowired
    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // ============================
    // CREATE Employee
    // ============================
    @PostMapping
    public ResponseEntity<UserData> createEmployee(@RequestBody UserData userdata) {
    	UserData saved= employeeRepository.save(userdata);

		return ResponseEntity.ok(saved);
    }
    
    //==========================================
    // logine
    //======================================
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LogineRequest request) {

    	  UserData user =employeeRepository .findByEmail(request.getEmail());

          // Check email exists
          if (user == null) {
              return ResponseEntity.status(401)
                      .body(new LogineResponse("Email not found!", false, null));
          }

          // Validate password
          if (!user.getPassword().equals(request.getPassword())) {
              return ResponseEntity.status(401)
                      .body(new LogineResponse("Wrong password!", false, null));
          }

          // SUCCESS → Return full user profile
          return ResponseEntity.ok(
                  new LogineResponse("Login successful!", true, user)
          );
    }
    
    
    

    // ============================
    // GET All Employees
    // ============================
    @GetMapping
    public ResponseEntity<List<UserData>> getAllEmployees() {
        return ResponseEntity.ok(employeeRepository.findAll());
    }

    // ============================
    // GET Employee by ID
    // ============================
    @GetMapping("/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable Long id) {

        return employeeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ============================
    // UPDATE Employee
    // ============================
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @RequestBody UserData newUser) {

        return employeeRepository.findById(id)
                .map(existing -> {
                    existing.setFullName(newUser.getFullName());
                    existing.setEmail(newUser.getEmail());
                   UserData upUser = employeeRepository.save(existing);
                    return ResponseEntity.ok(upUser);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ============================
    // DELETE Employee
    // ============================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {

        return employeeRepository.findById(id)
                .map(emp -> {
                    employeeRepository.delete(emp);
                    return ResponseEntity.ok("Employee deleted successfully");
                })
                .orElse(ResponseEntity.notFound().build());
    }
}