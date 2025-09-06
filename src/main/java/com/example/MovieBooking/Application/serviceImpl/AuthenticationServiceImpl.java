package com.example.MovieBooking.Application.serviceImpl;

import com.example.MovieBooking.Application.dto.LoginRequestDto;
import com.example.MovieBooking.Application.dto.LoginResponseDto;
import com.example.MovieBooking.Application.dto.RegisterRequestDto;
import com.example.MovieBooking.Application.entity.User;
import com.example.MovieBooking.Application.jwt.JwtService;
import com.example.MovieBooking.Application.repo.UserRepo;
import com.example.MovieBooking.Application.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Override
    public User registerNormalUser(RegisterRequestDto registerRequestDto) {

        if (userRepo.findByUsername(registerRequestDto.getUsername()).isPresent()){
            throw  new RuntimeException("User already registered.");

        }
        Set<String> roles = new HashSet<>();
        roles.add("ROLE_USER");

        User user = new User();
        user.setUsername(registerRequestDto.getUsername());
        user.setEmail(registerRequestDto.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDto.getPassword()));
        user.setRoles(roles);
        return userRepo.save(user);
    }

    @Override
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        User user = (User) userRepo.findByUsername(loginRequestDto.getUsername())
                .orElseThrow(()->new RuntimeException("User not found"));

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDto.getUsername(),
                        loginRequestDto.getPassword()
                )
        );
        String token = jwtService.generateToken(user);

        return LoginResponseDto.builder().jwtToken(token)
                .username(user.getUsername())
                .roles(user.getRoles())
                .build();
    }

    @Override
    public User registerAdminUser(RegisterRequestDto registerRequestDto) {
        if (userRepo.findByUsername(registerRequestDto.getUsername()).isPresent()){
            throw  new RuntimeException("User already registered.");

        }
        Set<String> roles = new HashSet<>();
        roles.add("ROLE_ADMIN");
        roles.add("ROLE_USER");

        User user = new User();
        user.setUsername(registerRequestDto.getUsername());
        user.setEmail(registerRequestDto.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDto.getPassword()));
        user.setRoles(roles);
        return userRepo.save(user);
    }
}
