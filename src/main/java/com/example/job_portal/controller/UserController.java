package com.example.job_portal.controller;



import com.example.job_portal.dto.LoginRequestDto;
import com.example.job_portal.dto.LoginResponseDto;
import com.example.job_portal.dto.UserRequestDto;
import com.example.job_portal.dto.UserResponseDto;
import com.example.job_portal.entity.User;
import com.example.job_portal.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public UserResponseDto registerUser(
            @Valid @RequestBody UserRequestDto dto){

        return userService.registerUser(dto);
    }
    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id){

        return userService.getUserById(id);
    }
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id){

        userService.deleteUser(id);

        return "User deleted successfully";
    }
    @PutMapping("/{id}")
    public UserResponseDto updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserRequestDto dto){

        return userService.updateUser(id, dto);
    }
    @PostMapping("/login")
    public LoginResponseDto login(
            @RequestBody LoginRequestDto dto){

        return userService.login(dto);
    }
}