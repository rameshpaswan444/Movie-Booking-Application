package com.example.MovieBooking.Application.service;

import com.example.MovieBooking.Application.dto.LoginRequestDto;
import com.example.MovieBooking.Application.dto.LoginResponseDto;
import com.example.MovieBooking.Application.dto.RegisterRequestDto;
import com.example.MovieBooking.Application.entity.User;

public interface AuthenticationService {

    public User registerNormalUser(RegisterRequestDto registerRequestDto);
    public LoginResponseDto login(LoginRequestDto loginRequestDto);
    public User registerAdminUser(RegisterRequestDto registerRequestDto);
}
