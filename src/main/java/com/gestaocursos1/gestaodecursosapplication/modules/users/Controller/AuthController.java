package com.gestaocursos1.gestaodecursosapplication.modules.users.Controller;

import com.gestaocursos1.gestaodecursosapplication.modules.users.DTOs.AuthRequestDTO;
import com.gestaocursos1.gestaodecursosapplication.modules.users.UseCases.CreateAuthUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")

public class AuthController {

    @Autowired
    CreateAuthUseCase createAuthUseCase;


    @PostMapping("/instructor")
    public ResponseEntity<?> execute(@RequestBody AuthRequestDTO authRequestDTO) {
        try {
            var result = createAuthUseCase.execute(authRequestDTO);
            return ResponseEntity.ok().body(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    @PostMapping("/student")
    public ResponseEntity<?> execute1(@RequestBody AuthRequestDTO authRequestDTO) {
        try {
            var result = createAuthUseCase.execute(authRequestDTO);
            return ResponseEntity.ok().body(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }
}





