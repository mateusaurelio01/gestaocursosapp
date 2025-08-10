package com.gestaocursos1.gestaodecursosapplication.modules.users.UseCases;

import com.gestaocursos1.gestaodecursosapplication.modules.users.Models.Modules;
import com.gestaocursos1.gestaodecursosapplication.modules.users.repository.CourseRepository;
import com.gestaocursos1.gestaodecursosapplication.modules.users.repository.ModuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateModuleUseCase {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    public UUID execute(Modules modules , UUID instructorId) throws Exception{
        var course=this.courseRepository.findById(modules.getCourse_id());

        if (course.isEmpty()){
            throw new RuntimeException("Curso não encontrado");
        }

        if (!course.get().getInstructor_id().equals(instructorId)){
            throw new UsernameNotFoundException("Curso não pertence ao instrutor");
        }

        var orderExists= this.moduleRepository.findByCourseIdAndOrderNumber(modules.getCourse_id()
                , modules.getOrderNumber());

        if (orderExists.isPresent()){
            throw new Exception("Order ja cadastrada para um outro módulo");
        }

        var titleExists = this.moduleRepository.findByTitle(modules.getTitle());
        if (titleExists.isPresent()){
            throw new Exception("Título já cadastrado para outro módulo");
        }


        var mymodule = Modules.builder()
                .course_id(modules.getCourse_id())
                .description(modules.getDescription())
                .orderNumber(modules.getOrderNumber())
                .build();
        mymodule = this.moduleRepository.save(mymodule);
        return mymodule.getModule_id();
    }
}
