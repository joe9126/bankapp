package com.joasasewe.bankapp.controller;

import org.springframework.web.bind.annotation.RestController;

import com.joasasewe.bankapp.dto.ApiResponse;
import com.joasasewe.bankapp.model.AuthenticationResponse;
import com.joasasewe.bankapp.model.User;
import com.joasasewe.bankapp.service.AuthenticationService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class AuthenticationController {
    private  final AuthenticationService authenticationService;

    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthenticationResponse>> register(@Valid @RequestBody User request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
            ApiResponse.success(HttpStatus.CREATED.value(), "Registration successful", authenticationService.register(request))
        );
       
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthenticationResponse>> login(@Valid @RequestBody User request){
        return ResponseEntity.status(HttpStatus.OK).body(
        
        ApiResponse.success(
            HttpStatus.OK.value(),"Login successful", authenticationService.authenticate(request) )
        );
    }    
    

}
