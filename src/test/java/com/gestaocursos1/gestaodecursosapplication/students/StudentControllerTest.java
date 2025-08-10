package com.gestaocursos1.gestaodecursosapplication.students;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gestaocursos1.gestaodecursosapplication.modules.users.Models.Course;
import com.gestaocursos1.gestaodecursosapplication.modules.users.Models.Enrollment;
import com.gestaocursos1.gestaodecursosapplication.modules.users.Models.Users;
import com.gestaocursos1.gestaodecursosapplication.modules.users.repository.CourseRepository;
import com.gestaocursos1.gestaodecursosapplication.modules.users.repository.EnrollmentRepository;
import com.gestaocursos1.gestaodecursosapplication.modules.users.repository.UserRepository;
import lombok.Data;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Optional;
import java.util.UUID;
@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "aluno" , roles = { "ALUNO" })
@ActiveProfiles("test")
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Mock
    private EnrollmentRepository enrollmentRepository;

    private UUID studentId;
    private UUID courseId;

    @BeforeEach
    void setup(){
        var student = Users.builder()
                .role("ALUNO")
                .password("jornadajava12")
                .name("nomedoaluno")
                .email("emaildoaluno@gmail.com")
                .build();
        student = userRepository.save(student);
        studentId=student.getId();


        var instructor = Users.builder()
                .role("PROFESSOR")
                .email("emaildoinstrutor@gmail.com")
                .password("password12")
                .name("nomedoprofessor")
                .build();
        instructor = userRepository.save(instructor);

        var course= Course.builder()
                .title("cursomock")
                .role("PROFESSOR")
                .instructor(instructor)
                .build();
        course = courseRepository.save(course);
        courseId=course.getId();


    }





    @Test
    void should_not_be_able_to_create_a_enrollment_if_student_is_incorrect() throws Exception {


        mockMvc.perform(
                MockMvcRequestBuilders.post("/students/enrollments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(courseId))
                        .requestAttr("userId" , studentId)


        ).andExpect(status().isOk());

    }

    @Test
    void should_not_be_able_to_create_a_enrollment_if_enrollment_exists() throws Exception{
        UUID studentId = UUID.randomUUID();
        UUID courseId=UUID.randomUUID();
        Enrollment existmyenrollment = Enrollment.builder()
                .studentId(studentId)
                .courseId(courseId)
                .build();
        when(enrollmentRepository.findByStudentIdAndCourseId(studentId,courseId))
                .thenReturn(Optional.of(existmyenrollment));


    }
}
