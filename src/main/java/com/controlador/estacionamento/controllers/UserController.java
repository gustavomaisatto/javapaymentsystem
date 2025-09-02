package com.controlador.estacionamento.controllers;

import com.controlador.estacionamento.dtos.AuthenticationRequest;
import com.controlador.estacionamento.dtos.AuthenticationResponse;
import com.controlador.estacionamento.dtos.UserRequest;
import com.controlador.estacionamento.dtos.UserResponse;
import com.controlador.estacionamento.entities.UserEntity;
import com.controlador.estacionamento.services.TokenService;
import com.controlador.estacionamento.services.UserService;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private TokenService tokenService;

    @Autowired
    private AuthenticationManager authenticationManager;


    @GetMapping
    public ResponseEntity<List<UserEntity>> list() {
        System.out.println("Chamaram o endpoint GET /api/v1/users");
        List<UserEntity> users = this.userService.getAll();
        return ResponseEntity.ok(users);
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> create(@RequestBody @Valid UserRequest userRequest) throws MessagingException, UnsupportedEncodingException {
        UserEntity user = userRequest.toModel();
        UserResponse userSaved = this.userService.save(user);
        return ResponseEntity.ok(userSaved);
    }

    @PutMapping
    public ResponseEntity<UserResponse> update(@RequestBody UserEntity user) throws MessagingException, UnsupportedEncodingException {
        return ResponseEntity.ok(this.userService.save(user));
    }

    @GetMapping("/verify")
    public String verifyUser(@Param("code") String code) {
        if (this.userService.verify(code)) {
            return "verify_success";
        } else {
            return "verify_failed";
        }
    }


    @GetMapping("/teste")
    public String teste() {
        return "Você está logado";
    }


}
