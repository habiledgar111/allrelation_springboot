package com.example.realtion.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.realtion.model.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {
    
}
