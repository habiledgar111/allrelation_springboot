package com.example.realtion.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.realtion.dto.DepartmentDTO;
import com.example.realtion.model.Department;
import com.example.realtion.repo.DepartmentRepo;
import com.example.realtion.service.DepartmentService;

import lombok.AllArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/department")
@AllArgsConstructor
public class DepartmentController {

    private final DepartmentRepo departmentRepo;
    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<DepartmentDTO> createDerparment(@RequestBody DepartmentDTO departmentDTO) {
        DepartmentDTO department = departmentService.createDepartment(departmentDTO);
        if( department == null){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.accepted().body(department);
    }
    

    @GetMapping
    public List<DepartmentDTO> getAllDepartment() {
        return departmentService.getallDepartment();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Department> getDetailDepartment(@PathVariable Long id){
        Department department = departmentService.getDetailDepartment(id);
        if (department == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(department);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable Long id){
        if (departmentService.deleteDepartment(id)){
            return ResponseEntity.accepted().body("Department Deleted Success"); 
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Department Not Found");
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<DepartmentDTO> updateDepartment(@PathVariable Long id, @RequestBody DepartmentDTO departmentDTO) {
        if(id == null || departmentDTO == null){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        departmentDTO.setId(id);
        departmentDTO = departmentService.updateDepartment(departmentDTO);
        if(departmentDTO != null){
            return ResponseEntity.accepted().body(departmentDTO);
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(departmentDTO);
    }
}
