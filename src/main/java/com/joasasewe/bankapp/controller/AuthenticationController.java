package com.joasasewe.bankapp.controller;

import org.springframework.web.bind.annotation.RestController;

import com.joasasewe.bankapp.model.AuthenticationResponse;
import com.joasasewe.bankapp.model.User;
import com.joasasewe.bankapp.service.AuthenticationService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class AuthenticationController {
    private  final AuthenticationService authenticationService;

    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(@RequestBody User request) {
        return ResponseEntity.ok(authenticationService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(@RequestBody User request){
        return ResponseEntity.ok(authenticationService.authenticate(request));
    }    
    
    @PostMapping("/funds-transfer")
    public ResponseEntity<String> securedUrl(){
        return ResponseEntity.ok("Hello from a secured URL");
    }

}
