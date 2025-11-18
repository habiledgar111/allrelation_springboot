package com.example.realtion.controller;

import java.util.List;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.realtion.dto.RegisterDTO;
import com.example.realtion.dto.UserDTO;
import com.example.realtion.model.User;
import com.example.realtion.service.UserService;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@AllArgsConstructor
@RequestMapping("/users")
public class UserController {
    
    private UserService userService;

    @GetMapping
    public List<UserDTO> getAllUser(){
        return userService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getDetailedUser(@PathVariable Long id){
        User user = userService.getDetailedUser(id);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(user);
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody RegisterDTO registerDTO) {
        UserDTO user = userService.createUserandEmployee(registerDTO);
        if(user == null){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed When Create User And Employee");
        }
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id,@RequestBody UserDTO userDTO){
        if(userDTO == null){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        userDTO.setId(id);
        User user = userService.updatUser(userDTO);
        if(user == null){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed When Create User And Employee");
        }
        return ResponseEntity.accepted().body(user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id){
        if(id == null){
            return ResponseEntity.badRequest().build();
        }
        if(!userService.deleteUser(id)){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.accepted().body("User Success Deleted");
    }
    
}
