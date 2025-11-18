package com.example.realtion.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.realtion.dto.DepartmentDTO;
import com.example.realtion.dto.mapper.DepartmentMapper;
import com.example.realtion.model.Department;
import com.example.realtion.repo.DepartmentRepo;
import com.example.realtion.util.Updater;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DepartmentService {
    private final DepartmentRepo departmentRepo;
    private final DepartmentMapper departmentMapper;

    public DepartmentDTO createDepartment(DepartmentDTO departmentDTO){
        Department department = new Department(departmentDTO.getId(),departmentDTO.getName());
        department = departmentRepo.save(department);
        return departmentMapper.toDto(department);
    }

    public List<DepartmentDTO> getallDepartment(){
        return departmentMapper.toDto(departmentRepo.findAll());
    }

    public Department getDetailDepartment(Long id){
        return departmentRepo.findById(id).orElse(null);
    }

    public DepartmentDTO updateDepartment(DepartmentDTO departmentDTO){
        Department department = departmentRepo.findById(departmentDTO.getId()).orElse(null);
        if(department != null){
            Updater.updateByFieldChecker(departmentDTO, department);
            departmentRepo.save(department);
            return departmentMapper.toDto(department);
        }
        return null;
    }

    public Boolean deleteDepartment(Long id){
        Department department = getDetailDepartment(id);
        if (department == null){
            return false;
        }
        departmentRepo.delete(department);
        return true;
    }
}
