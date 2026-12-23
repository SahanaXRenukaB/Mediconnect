package com.edutech.progressive.controller;

import com.edutech.progressive.dto.LoginRequest;
import com.edutech.progressive.dto.LoginResponse;
import com.edutech.progressive.dto.UserRegistrationDTO;
import com.edutech.progressive.entity.User;

import com.edutech.progressive.service.impl.UserLoginServiceImpl;
import com.edutech.progressive.jwt.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/user")
public class UserLoginController {

    @Autowired
    private UserLoginServiceImpl userLoginService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(
            @RequestBody UserRegistrationDTO registrationDTO) {

        try {

            userLoginService.registerUser(registrationDTO);

            User user = userLoginService.getUserByUsername(
                    registrationDTO.getUsername());

            if (user == null) {
                return ResponseEntity.status(
                        HttpStatus.BAD_REQUEST)
                        .body("User registration failed");
            }

            user.setPassword(null);

            return ResponseEntity.status(
                    HttpStatus.CREATED).body(user);

        } catch (Exception e) {

            return ResponseEntity.status(
                    HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(
            @RequestBody LoginRequest loginRequest) {

        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );

            String token = jwtUtil.generateToken(
                    loginRequest.getUsername());

            User user = userLoginService.getUserByUsername(
                    loginRequest.getUsername());

            if (user == null) {
                return ResponseEntity.status(
                        HttpStatus.UNAUTHORIZED).build();
            }

            Integer patientId = null;
            Integer doctorId = null;

            if (user.getPatient() != null) {
                patientId = user.getPatient().getPatientId();
            }

            if (user.getDoctor() != null) {
                doctorId = user.getDoctor().getDoctorId();
            }

            LoginResponse response = new LoginResponse(
                    token,
                    user.getRole(),
                    user.getUserId(),
                    patientId,
                    doctorId
            );

            return ResponseEntity.ok(response);

        } catch (Exception e) {

            return ResponseEntity.status(
                    HttpStatus.UNAUTHORIZED).build();
        }
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getUserDetails(
            @PathVariable("userId") int userId) {

        try {

            User user = userLoginService.getUserDetails(userId);

            if (user == null) {
                return ResponseEntity.status(
                        HttpStatus.BAD_REQUEST)
                        .body("User not found with ID: " + userId);
            }

            user.setPassword(null);

            return ResponseEntity.ok(user);

        } catch (Exception e) {

            return ResponseEntity.status(
                    HttpStatus.BAD_REQUEST)
                    .body("User not found with ID: " + userId);
        }
    }
}