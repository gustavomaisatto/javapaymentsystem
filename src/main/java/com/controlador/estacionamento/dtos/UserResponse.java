package com.controlador.estacionamento.dtos;

import com.controlador.estacionamento.entities.UserEntity;

public record UserResponse(int id, String name, String email, String password, String cpf) {
    public UserEntity toModel(){
        return new UserEntity(name, email, password, cpf);
    }
}
