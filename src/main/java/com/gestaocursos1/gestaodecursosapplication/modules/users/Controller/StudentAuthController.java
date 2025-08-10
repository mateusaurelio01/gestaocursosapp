package com.gestaocursos1.gestaodecursosapplication.modules.users.Controller;

import com.gestaocursos1.gestaodecursosapplication.modules.users.DTOs.AuthRequestDTO;
import com.gestaocursos1.gestaodecursosapplication.modules.users.UseCases.CreateStudentAuthUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class StudentAuthController {
    @Autowired
    private CreateStudentAuthUseCase createStudentAuthUseCase;

    public String execute(AuthRequestDTO authRequestDTO){
       return createStudentAuthUseCase.execute(authRequestDTO);
    }
}
