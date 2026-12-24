package com.joasasewe.bankapp.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.joasasewe.bankapp.exception.UsernameAlreadyExistsException;
import com.joasasewe.bankapp.model.AuthenticationResponse;
import com.joasasewe.bankapp.model.User;
import com.joasasewe.bankapp.repository.UserRepository;

@Service
public class AuthenticationService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    
    public AuthenticationService(UserRepository userRepository, JwtService jwtService, PasswordEncoder passwordEncoder,AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    public AuthenticationResponse register(User request){
        String username = request.getUsername();
        if(username==null || username.isBlank()){
            throw new IllegalArgumentException("Username cannot be empty");
        }
        username = username.trim();
        if(userRepository.existsByUsername(username)){
            throw new UsernameAlreadyExistsException("Username is already taken");
        }
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        user = userRepository.save(user);
        String token = jwtService.generateWebToken(user);
        return new AuthenticationResponse(token);
    }

    public AuthenticationResponse authenticate(User request){
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getUsername(), 
                request.getPassword())
        );

        User user = userRepository.findByUsername(request.getUsername()).orElseThrow();
        String token = jwtService.generateWebToken(user);
        return new AuthenticationResponse(token);
    }
}
