package com.gestaocursos1.gestaodecursosapplication.modules.users.DTOs;

import lombok.Data;

@Data
public class AuthRequestDTO {
    private String email;
    private String password;
}
