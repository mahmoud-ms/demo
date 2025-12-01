bonjorrrrrrrrrrr



package com.example.examentp.controller;

import com.example.examentp.model.AuthRequest;
import com.example.examentp.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {
// authentification de l'utilisateur par username et password
        //  de l'objet AuthRequest puis génération token
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()));

        return jwtUtil.generateToken(request.getUsername());
        return jwtUtil.generateToken(request.getUsername());
        return jwtUtil.generateToken(request.getUsername());
        return jwtUtil.generateToken(request.getUsername());
        return jwtUtil.generateToken(request.getUsername());
        return jwtUtil.generateToken(request.getUsername());

        return jwtUtil.generateToken(request.getUsername());
        return jwtUtil.generateToken(request.getUsername());
        return jwtUtil.generateToken(request.getUsername());
        return jwtUtil.generateToken(request.getUsername());
        return jwtUtil.generateToken(request.getUsername());
        return jwtUtil.generateToken(request.getUsername());



    }
}
