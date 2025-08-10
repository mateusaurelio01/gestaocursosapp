package com.gestaocursos1.gestaodecursosapplication.modules.users.Controller;

import com.gestaocursos1.gestaodecursosapplication.modules.users.DTOs.CourseDTO;
import com.gestaocursos1.gestaodecursosapplication.modules.users.UseCases.CreateCourseUseCase;
import com.gestaocursos1.gestaodecursosapplication.modules.users.exceptions.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/course")
public class CreateCourseController {

    @Autowired
    private CreateCourseUseCase createCourseUseCase;



    @PostMapping("/")
    public ResponseEntity<?> create(@RequestBody CourseDTO courseDTO){
        try {
            var result = createCourseUseCase.execute(courseDTO);
            return ResponseEntity.ok().body(result);
        } catch (ValidationException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }
}
