package com.gestaocursos1.gestaodecursosapplication.modules.users.Controller;

import com.gestaocursos1.gestaodecursosapplication.modules.users.UseCases.CreateEnrollmentUseCase;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private CreateEnrollmentUseCase createEnrollmentUseCase;

    @PostMapping("/enrollments")
    @PreAuthorize("hasRole('ALUNO')")
    public ResponseEntity<?>create(HttpServletRequest request , @RequestBody UUID courseId){
        var userId=request.getAttribute("userId");

        try {
           var result = createEnrollmentUseCase.execute(courseId , UUID.fromString(userId.toString()));
           return ResponseEntity.ok().body(result);
        }catch (Exception e){
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }
}
