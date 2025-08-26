package com.controlador.estacionamento.services;

import com.controlador.estacionamento.dtos.UserResponse;
import com.controlador.estacionamento.dtos.UserUpdateDto;
import com.controlador.estacionamento.entities.UserEntity;
import com.controlador.estacionamento.repositories.UserRepository;
import com.controlador.estacionamento.util.RandomString;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncode;

    public UserResponse save(UserEntity user){
        if (this.userRepository.findByEmail(user.getEmail()) != null) {
            throw new RuntimeException("This email already exists!");
        } else {
            String encodedPassword = passwordEncode.encode(user.getPassword());
            user.setPassword(encodedPassword);
            String randomCode = RandomString.generateRandomString(32);
            user.setVerificationCode(randomCode);
            user.setEnabled(false);
            UserEntity saveduser = this.userRepository.save(user);
            UserResponse userResponse = new UserResponse(saveduser.getId(), saveduser.getName(), saveduser.getEmail(), saveduser.getPassword(), saveduser.getCpf());
            return userResponse;
        }
    }

    public UserEntity getById(UUID id){
            return this.userRepository.findById(id).orElseThrow(() -> new RuntimeException("Usuário não encontrado."));
    }
    public List<UserEntity> getAll() {
        return this.userRepository.findAll();
    }

    public UserEntity update(UUID id, UserUpdateDto dto) {
        UserEntity user = this.getById(id);
        if (dto.getName() != null) {
            user.setName(dto.getName());
        }
        if (dto.getEmail() != null) {
            user.setEmail(dto.getEmail());
        }
        if (dto.getPassword() != null) {
            user.setPassword(dto.getPassword());
        }
        return this.userRepository.save(user);
    }
}
