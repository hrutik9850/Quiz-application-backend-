package com.example.web.application.quiz.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.example.web.application.quiz.Entity.UserData;


@Repository
public interface EmployeeRepository extends JpaRepository<UserData, Long> {

    // Custom finder examples (optional)
    UserData findByEmail(String email);

    List<UserData> findByDepartment(String department);
}