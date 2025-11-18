package com.example.realtion.dto.mapper;


import java.util.List;

import org.mapstruct.Mapper;

import com.example.realtion.dto.DepartmentDTO;
import com.example.realtion.model.Department;

@Mapper(componentModel = "spring", uses = EmployeeMapper.class)
public interface DepartmentMapper {
    DepartmentDTO toDto(Department department);
    // Department toEntity(DepartmentDTO departmentDTO);
    List<DepartmentDTO> toDto(List<Department> department);
}
