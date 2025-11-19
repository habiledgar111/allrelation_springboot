package com.example.realtion.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.realtion.dto.EmployeeDTO;
import com.example.realtion.dto.RegisterDTO;
import com.example.realtion.dto.UserDTO;
import com.example.realtion.dto.mapper.EmployeeMapper;
import com.example.realtion.model.Department;
import com.example.realtion.model.Employee;
import com.example.realtion.repo.EmployeeRepo;
import com.example.realtion.util.Checker;
import com.example.realtion.util.Updater;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@AllArgsConstructor
public class EmployeeService {
    private final EmployeeRepo employeeRepo;
    private final EmployeeMapper employeeMapper;
    private final UserService userService;
    private final DepartmentService departmentService;

    public List<EmployeeDTO> getAllEmployee(){
        return employeeMapper.toDto(employeeRepo.findAll());
    }

    public Employee getDetailedEmployee(Long id){
        return employeeRepo.findById(id).orElse(null);
    }

    public EmployeeDTO getDetailedEmployeeDTO(Long id){
        return employeeMapper.toDto(employeeRepo.findById(id).orElse(null));
    }

    public EmployeeDTO createEmployee(RegisterDTO registerDTO){
        if (registerDTO == null){
            return null;
        }
        UserDTO userDTO = userService.createUserandEmployee(registerDTO);
        log.info("ini userDto{}", userDTO);
        EmployeeDTO employeeDTO = employeeMapper.toDto(getDetailedEmployee(userDTO.getId()));
        log.info("ini employeeDto{}", employeeDTO);
        if(employeeDTO == null){
            return null;
        }
        return employeeDTO;
    }

    public EmployeeDTO updateEmployee(EmployeeDTO employeeDTO){
        Employee employee = getDetailedEmployee(employeeDTO.getId());
        if (employee == null){
            return null;
        }
        Updater.updateByFieldChecker(employeeDTO, employee);
        return employeeMapper.toDto(employeeRepo.save(employee));
    }

    public Boolean deleteEmploye(Long id){
        Employee employee = getDetailedEmployee(id);
        if (employee == null){
            return false;
        }
        employeeRepo.delete(employee);
        return true;
    }

    public EmployeeDTO asignEmployeetoDepartment(Long idEmp, Long idDept){
        Employee emp = getDetailedEmployee(idEmp);
        Department dept = departmentService.getDetailDepartmentNoDTO(idDept);
        if(emp == null || dept == null){
            return null;
        }
        emp.setDepartment(dept);
        return employeeMapper.toDto(employeeRepo.save(emp));
    }

    public EmployeeDTO assignManager(Long idEmp, Long idMan){
        Employee emp = getDetailedEmployee(idEmp);
        Employee man = getDetailedEmployee(idMan);
        if(Checker.anyNull(emp,man)){
            return null;
        }
        emp.setManager(man);
        return employeeMapper.toDto(employeeRepo.save(emp));
    }
}
