package com.example.MovieBooking.Application.controller;

import com.example.MovieBooking.Application.dto.LoginRequestDto;
import com.example.MovieBooking.Application.dto.LoginResponseDto;
import com.example.MovieBooking.Application.dto.RegisterRequestDto;
import com.example.MovieBooking.Application.entity.User;
import com.example.MovieBooking.Application.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/registerNormalUser")
    public ResponseEntity<User> registerNormalUser(@RequestBody RegisterRequestDto registerRequestDto){
            return ResponseEntity.ok(authenticationService.registerNormalUser(registerRequestDto));

    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto  loginRequestDto){
        return ResponseEntity.ok(authenticationService.login(loginRequestDto));
    }
}
