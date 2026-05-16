package com.example.fitness.controller;

import com.example.fitness.DTO.LoginRequest;
import com.example.fitness.DTO.LoginResponse;
import com.example.fitness.DTO.RegisterRequest;
import com.example.fitness.DTO.UserResponse;
import com.example.fitness.model.User;
import com.example.fitness.security.JWTUtils;
import com.example.fitness.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    private final JWTUtils jwtUtils;

    @PostMapping("/register")
    public UserResponse register(@Valid  @RequestBody RegisterRequest registerRequest){
        System.out.println(registerRequest);
        return userService.registerUser(registerRequest);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest){
        try {
            User user=userService.authenticate(loginRequest);
            String token=jwtUtils.generateToken(user.getId(),user.getRole().name());

            return ResponseEntity.ok(new LoginResponse(token,userService.mapToResponse(user)));

        }catch (Exception e){
            e.printStackTrace();
           return  ResponseEntity.status(401).build();
        }


    }
}
