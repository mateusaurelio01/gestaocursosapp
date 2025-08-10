package com.gestaocursos1.gestaodecursosapplication.modules.users.Controller;

import com.gestaocursos1.gestaodecursosapplication.modules.users.Models.Modules;
import com.gestaocursos1.gestaodecursosapplication.modules.users.UseCases.CreateModuleUseCase;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/module")
@PreAuthorize("hasRole('PROFESSOR')")
public class ModuleController {

    @Autowired
    private CreateModuleUseCase createModuleUseCase;

    @PostMapping("/post")
    public ResponseEntity<?>Create(HttpServletRequest request ,@RequestBody @Valid Modules modules){
        try {
            var userId=request.getAttribute("userId").toString();
            var result =this.createModuleUseCase.execute(modules , UUID.fromString(userId));
            return ResponseEntity.ok().body(result);
        }catch (Exception e){
            return ResponseEntity.status(400).body(e.getMessage());
        }


    }
}
