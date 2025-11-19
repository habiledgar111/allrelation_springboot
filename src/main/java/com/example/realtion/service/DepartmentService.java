package com.example.realtion.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.realtion.dto.DepartmentDTO;
import com.example.realtion.dto.mapper.DepartmentMapper;
import com.example.realtion.model.Department;
import com.example.realtion.repo.DepartmentRepo;
import com.example.realtion.util.Updater;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@AllArgsConstructor
public class DepartmentService {
    private final DepartmentRepo departmentRepo;
    private final DepartmentMapper departmentMapper;

    public DepartmentDTO createDepartment(DepartmentDTO departmentDTO){
        Department department = Department.builder().name(departmentDTO.getName()).build();
        department = departmentRepo.save(department);
        return departmentMapper.toDto(department);
    }

    public List<DepartmentDTO> getallDepartment(){
        return departmentMapper.toDto(departmentRepo.findAll());
    }

    public DepartmentDTO getDetailDepartment(Long id){
        return departmentMapper.toDto(departmentRepo.findById(id).orElse(null));
    }

    public Department getDetailDepartmentNoDTO(Long id){
        return departmentRepo.findById(id).orElse(null);
    }

    public DepartmentDTO updateDepartment(DepartmentDTO departmentDTO){
        log.info("id == {}",departmentDTO.getId());
        Department department = getDetailDepartmentNoDTO(departmentDTO.getId());
        if(department != null){
            Updater.updateByFieldChecker(departmentDTO, department);
            departmentRepo.save(department);
            return departmentMapper.toDto(department);
        }
        return null;
    }

    public Boolean deleteDepartment(Long id){
        DepartmentDTO department = getDetailDepartment(id);
        if (department == null){
            return false;
        }
        departmentRepo.deleteById(department.getId());
        return true;
    }
}
