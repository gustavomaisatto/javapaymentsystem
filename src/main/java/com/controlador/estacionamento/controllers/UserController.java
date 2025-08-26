package com.controlador.estacionamento.controllers;

import com.controlador.estacionamento.dtos.UserRequest;
import com.controlador.estacionamento.dtos.UserResponse;
import com.controlador.estacionamento.entities.UserEntity;
import com.controlador.estacionamento.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<UserEntity>> list() {
        System.out.println("Chamaram o endpoint GET /api/v1/users");
        List<UserEntity> users = this.userService.getAll();
        return ResponseEntity.ok(users);
    }

    @PostMapping
    public ResponseEntity<UserResponse> create(@RequestBody @Valid UserRequest userRequest) {
        UserEntity user = userRequest.toModel();
        UserResponse userSaved = this.userService.save(user);
        return ResponseEntity.ok(userSaved);
    }

    @PutMapping
    public ResponseEntity<UserResponse> update(@RequestBody UserEntity user) {
        return ResponseEntity.ok(this.userService.save(user));
    }
}
