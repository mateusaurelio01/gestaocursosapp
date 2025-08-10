package com.gestaocursos1.gestaodecursosapplication.modules.users.UseCases;

import com.gestaocursos1.gestaodecursosapplication.modules.users.Models.Enrollment;
import com.gestaocursos1.gestaodecursosapplication.modules.users.repository.CourseRepository;
import com.gestaocursos1.gestaodecursosapplication.modules.users.repository.EnrollmentRepository;
import com.gestaocursos1.gestaodecursosapplication.modules.users.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateEnrollmentUseCase {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public UUID execute(UUID courseId , UUID studentId) throws Exception{
        var student = this.userRepository.findById(studentId);
        if (student.isEmpty()){
            throw new Exception("Aluno incorreto");
        }

        var course = this.courseRepository.findById(courseId);
        if (course.isEmpty()){
            throw new Exception("Curso incorreto");
        }

        //validar se um estudante nao tem a inscrição para o curso
        var enrollment = this.enrollmentRepository.findByStudentIdAndCourseId(studentId ,courseId);
        if (enrollment.isPresent()){
            throw new Exception("Já existe uma inscrição para este curso ");

        }

        var enrollmentuser = Enrollment.builder()
                .courseId(courseId)
                .studentId(studentId)
                .build();
       var enrollmentmodel =  this.enrollmentRepository.save(enrollmentuser);
       return enrollmentuser.getId();


    }
}
