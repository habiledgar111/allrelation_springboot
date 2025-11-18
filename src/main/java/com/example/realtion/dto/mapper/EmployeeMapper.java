package com.example.realtion.dto.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.realtion.dto.EmployeeDTO;
import com.example.realtion.model.Employee;

@Mapper(componentModel = "spring", uses = SkillMapper.class)
public interface EmployeeMapper {
    
    @Mapping(target = "department", source = "department.id")
    @Mapping(target = "manager", source = "manager.name")
    @Mapping(target = "user", source = "user.id")
    EmployeeDTO toDto(Employee employee);
    List<EmployeeDTO> toDto(List<Employee> employees);
    // Employee toEntity(EmployeeDTO employeeDTO);
}
