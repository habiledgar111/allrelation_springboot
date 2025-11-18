package com.example.realtion.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
// @Table(name = "employee")
public class Employee {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    //fk to department
    @ManyToOne
    @JoinColumn(name = "department_id", referencedColumnName = "id")
    private Department department;

    //fk to manager
    @ManyToOne
    @JoinColumn(name = "manager_id", referencedColumnName = "id")
    private Employee manager;

    //fk to user one to one
    @OneToOne(mappedBy = "employee",cascade = CascadeType.ALL)
    private User user;

    //fk to skill
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "employee_skill",
        joinColumns = @JoinColumn(name = "employeeId", referencedColumnName = "id"),
        inverseJoinColumns = @JoinColumn(name = "skillId", referencedColumnName = "id")
    )
    @JsonManagedReference
    private List<Skill> skills;
}
