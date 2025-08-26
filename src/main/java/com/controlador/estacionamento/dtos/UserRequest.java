package com.controlador.estacionamento.dtos;

import com.controlador.estacionamento.entities.UserEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserRequest(@NotNull(message = "O nome não pode ser null") @NotBlank(message = "O nome não pode ser vazio") String name,
                          @NotNull(message = "O email não pode ser null") @NotBlank(message = "O email não pode ser vazio") @Email String email,
                          @NotNull(message = "A senha não pode ser null") @NotBlank(message = "A senha não pode ser vazio") @Size(min = 8, message = "A senha deve conter no mínimo 8 caracteres") String password,
                          @NotNull(message = "O cpf não pode ser null") @NotBlank(message = "O cpf não pode ser vazio") String cpf) {
    public UserEntity toModel(){
        return new UserEntity(name, email, password, cpf);
    }
}
