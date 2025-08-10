package com.gestaocursos1.gestaodecursosapplication.modules.users.repository;

import com.gestaocursos1.gestaodecursosapplication.modules.users.Models.Enrollment;
import org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface EnrollmentRepository extends JpaRepository<Enrollment , UUID> {
    Optional<Enrollment>findByStudentIdAndCourseId(UUID studentId , UUID courseId);
}
