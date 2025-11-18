package com.example.realtion.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.realtion.model.Department;

public interface DepartmentRepo extends JpaRepository<Department, Long> {
    
}
