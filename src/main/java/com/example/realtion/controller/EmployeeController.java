package com.example.realtion.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.realtion.dto.EmployeeDTO;
import com.example.realtion.dto.RegisterDTO;
import com.example.realtion.model.Employee;
import com.example.realtion.service.EmployeeService;
import com.example.realtion.util.Checker;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@AllArgsConstructor
@RequestMapping("/employee")
public class EmployeeController {
    private EmployeeService employeeService;


    @GetMapping("/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable long id) {
        EmployeeDTO employee = employeeService.getDetailedEmployeeDTO(id);
        if(employee != null){
            return ResponseEntity.ok(employee);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }

    @GetMapping
    public List<EmployeeDTO> getAllEmployees() {
        return employeeService.getAllEmployee();
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody RegisterDTO registerDTO) {
        if(registerDTO == null){
            return ResponseEntity.noContent().build();
        }

        EmployeeDTO resEmployeeDTO = employeeService.createEmployee(registerDTO);
        if (resEmployeeDTO == null){
        return ResponseEntity.internalServerError().build();
        }

        return ResponseEntity.accepted().body(resEmployeeDTO);
    }    

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id,@RequestBody EmployeeDTO employeeDTO){
        EmployeeDTO employee = employeeService.updateEmployee(employeeDTO);
        if(employee == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee Not Found");
        }
        return ResponseEntity.accepted().body(employee);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id){
        if(!employeeService.deleteEmploye(id)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee Not Found");
        }
        return ResponseEntity.accepted().build();
    }

    @PutMapping("/{id}/department/{id2}")
    public ResponseEntity<?> asignEmptoDept(@PathVariable Long id, @PathVariable Long id2){
        if(id == null||id2 == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Id Employee/Department Not Include");
        }
        EmployeeDTO emp = employeeService.asignEmployeetoDepartment(id, id2);
        if (emp == null) return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        return ResponseEntity.accepted().body(emp);
    }

    @PutMapping("/{idEmp}/manager/{idMan}")
    public ResponseEntity<?> assignManager(@PathVariable Long idEmp, @PathVariable Long idMan) {
        EmployeeDTO emp = employeeService.assignManager(idEmp, idMan);
        if(Checker.anyNull(emp)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employe or Manager Not Found");
        }
        return ResponseEntity.accepted().body(emp);
    }
}
