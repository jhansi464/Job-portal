package com.example.job_portal.service;



import com.example.job_portal.dto.LoginRequestDto;
import com.example.job_portal.dto.LoginResponseDto;
import com.example.job_portal.dto.UserRequestDto;
import com.example.job_portal.dto.UserResponseDto;
import com.example.job_portal.entity.User;
import com.example.job_portal.exception.UserNotFoundException;
import com.example.job_portal.repository.UserRepository;
import com.example.job_portal.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserResponseDto registerUser(UserRequestDto dto){

        Optional<User> existingUser =
                userRepository.findByEmail(dto.getEmail());

        if(existingUser.isPresent()){
            throw new IllegalArgumentException("Email already exists");
        }

        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(
                passwordEncoder.encode(
                        dto.getPassword()
                )
        );
        if(!passwordEncoder.matches(
                dto.getPassword(),
                user.getPassword())){

            throw new IllegalArgumentException(
                    "Invalid password"
            );
        }
        user.setRole(dto.getRole());

        User savedUser = userRepository.save(user);

        return new UserResponseDto(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
    public User getUserById(Long id){

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id: " + id
                        )
                );
    }
    public void deleteUser(Long id){

        if(!userRepository.existsById(id)){
            throw new UserNotFoundException(
                    "User not found with id: " + id
            );
        }

        userRepository.deleteById(id);
    }
    public UserResponseDto updateUser(Long id, UserRequestDto dto){

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id: " + id
                        )
                );

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(
                passwordEncoder.encode(
                        dto.getPassword()
                )
        );
        user.setRole(dto.getRole());

        User updatedUser = userRepository.save(user);

        return new UserResponseDto(
                updatedUser.getId(),
                updatedUser.getName(),
                updatedUser.getEmail(),
                updatedUser.getRole()
        );
    }
    public LoginResponseDto login(
            LoginRequestDto dto){

        User user = userRepository.findByEmail(
                        dto.getEmail()
                )
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "Invalid email"
                        )
                );

        if(!passwordEncoder.matches(
                dto.getPassword(),
                user.getPassword())){

            throw new IllegalArgumentException(
                    "Invalid password"
            );
        }
        String token =
                jwtService.generateToken(
                        user.getEmail()
                );

        return new LoginResponseDto(token);
    }
}