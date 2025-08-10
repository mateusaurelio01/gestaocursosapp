package com.gestaocursos1.gestaodecursosapplication.modules.users.UseCases;

import com.gestaocursos1.gestaodecursosapplication.modules.users.DTOs.CourseDTO;
import com.gestaocursos1.gestaodecursosapplication.modules.users.Models.Course;
import com.gestaocursos1.gestaodecursosapplication.modules.users.Models.Users;
import com.gestaocursos1.gestaodecursosapplication.modules.users.exceptions.ValidationException;
import com.gestaocursos1.gestaodecursosapplication.modules.users.repository.CourseRepository;
import com.gestaocursos1.gestaodecursosapplication.modules.users.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateCourseUseCase {



    @Autowired
    private CourseRepository courseRepository;


    @Autowired
    private UserRepository userRepository;



    public String execute(CourseDTO courseDTO) throws Exception {
        if (courseDTO.getDescription()==null || courseDTO.getTitle()==null){
            throw new ValidationException("Campos obrigatórios não foram preenchidos");
        }

        if (!userRepository.existsById(courseDTO.getInstructor_id())){
            throw new Exception("Id do instrutor incorreto");
        }

        if (courseDTO.getRole()=="ALUNO" && courseDTO.getRole()==null){
            throw new ValidationException("Aluno não tem permissão para criar ou acessar cursos");
        }



        Course mycourse = Course.builder()
                .description(courseDTO.getDescription())
                .title(courseDTO.getTitle())
                .instructor_id(courseDTO.getInstructor_id())
                .build();

        var courseEntity = courseRepository.save(mycourse);
        return courseEntity.getId().toString();
    }
}
