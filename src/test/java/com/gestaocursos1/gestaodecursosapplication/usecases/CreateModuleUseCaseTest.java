package com.gestaocursos1.gestaodecursosapplication.usecases;

import com.gestaocursos1.gestaodecursosapplication.modules.users.Models.Course;
import com.gestaocursos1.gestaodecursosapplication.modules.users.Models.Modules;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.gestaocursos1.gestaodecursosapplication.modules.users.UseCases.CreateModuleUseCase;
import com.gestaocursos1.gestaodecursosapplication.modules.users.repository.CourseRepository;
import com.gestaocursos1.gestaodecursosapplication.modules.users.repository.ModuleRepository;
import org.hibernate.validator.constraints.ModCheck;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.client.HttpClientErrorException;

import java.util.Optional;
import java.util.UUID;
@ExtendWith(MockitoExtension.class)
public class CreateModuleUseCaseTest {

    @InjectMocks
    CreateModuleUseCase createModuleUseCase;

    @Mock
    CourseRepository courseRepository;

    @Mock
    ModuleRepository moduleRepository;

    @Test
    public void should_be_able_to_create_a_new_module(){

        UUID courseRandomId= UUID.randomUUID();
        UUID instructorId=UUID.randomUUID();
        UUID moduleId= UUID.randomUUID();

        Course course = new Course();
        course.setId(courseRandomId);
        course.setInstructor_id(instructorId);

        var createmodulerequest =Modules.builder()
                .module_id(moduleId)
                .title("title_test")
                .description("teste")
                .orderNumber(1)
                .course_id(courseRandomId)
                .build();

        var module = Modules.builder()
                .module_id(createmodulerequest.getModule_id())
                .title(createmodulerequest.getTitle())
                .orderNumber(createmodulerequest.getOrderNumber())
                .course_id(createmodulerequest.getCourse_id())
                .description(createmodulerequest.getDescription())
                .instructorId(createmodulerequest.getInstructorId())
                .build();
        when(courseRepository.findById(courseRandomId))
                .thenReturn(Optional.of(course));
        when(moduleRepository.findByCourseIdAndOrderNumber(courseRandomId , createmodulerequest.getOrderNumber()))
                .thenReturn(Optional.empty());
        when(moduleRepository.save(any())).thenReturn(module);

        module = this.moduleRepository.save(module);

        try {
           var id= this.createModuleUseCase.execute(createmodulerequest , instructorId);
           assertNotNull(id);
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }


    @Test
    public void should_not_be_able_to_create_module_if_course_not_exists(){
        UUID courseId=UUID.randomUUID();
        UUID instructor_id=UUID.randomUUID();
        when(courseRepository.findById(courseId)).thenReturn(Optional.empty());

        var modulerequest = Modules.builder()
                .course_id(courseId)
                .build();

        Exception exception = assertThrows(RuntimeException.class , () -> {
            this.createModuleUseCase.execute(modulerequest , instructor_id);
        });

        assertEquals("Curso não encontrado" , exception.getMessage());


    }
}
