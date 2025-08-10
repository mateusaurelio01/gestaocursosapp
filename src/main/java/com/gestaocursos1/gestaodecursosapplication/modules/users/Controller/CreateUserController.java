package com.gestaocursos1.gestaodecursosapplication.modules.users.Controller;

import com.gestaocursos1.gestaodecursosapplication.modules.users.DTOs.UserDTO;
import com.gestaocursos1.gestaodecursosapplication.modules.users.UseCases.CreateUserUseCase;
import com.gestaocursos1.gestaodecursosapplication.modules.users.exceptions.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class CreateUserController {

    @Autowired
    private CreateUserUseCase createUserUseCase;

    @PostMapping("/post")
    public ResponseEntity execute(@RequestBody UserDTO userDTO) throws ValidationException {
        var result= this.createUserUseCase.execute(userDTO);
        return ResponseEntity.ok().body(result);
    }
}
