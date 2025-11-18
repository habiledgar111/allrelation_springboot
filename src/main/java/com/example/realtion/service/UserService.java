package com.example.realtion.service;

import java.rmi.registry.RegistryHandler;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.realtion.dto.RegisterDTO;
import com.example.realtion.dto.UserDTO;
import com.example.realtion.dto.mapper.UserMapper;
import com.example.realtion.model.Employee;
import com.example.realtion.model.User;
import com.example.realtion.repo.UserRepo;
import com.example.realtion.util.Updater;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@AllArgsConstructor
public class UserService {
    UserRepo userRepo;
    UserMapper userMapper;
    public List<UserDTO> getAll(){
        return userMapper.toDto(userRepo.findAll());
    }

    public User getDetailedUser(Long id){
        return userRepo.findById(id).orElse(null);
    }

    public UserDTO createUserandEmployee(RegisterDTO registerDTO){
        User user = new User();
        Employee employee = new Employee();
        user.setEmail(registerDTO.getEmail());
        user.setPassword(registerDTO.getPassword());
        employee.setName(registerDTO.getName());
        user.setEmployee(employee);
        return userMapper.toDto(userRepo.save(user));
    }

    public User updatUser(UserDTO userDTO){
        User user = getDetailedUser(userDTO.getId());
        if (user == null){
            return null;
        }
        Updater.updateByFieldChecker(userDTO, user);
        return userRepo.save(user);
    }

    public Boolean deleteUser(Long id){
        User user = getDetailedUser(id);
        if (user == null){
            return false;
        }
        userRepo.delete(user);
        return true;
    }
}
