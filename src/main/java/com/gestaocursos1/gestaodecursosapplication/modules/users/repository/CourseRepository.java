package com.gestaocursos1.gestaodecursosapplication.modules.users.repository;

import com.gestaocursos1.gestaodecursosapplication.modules.users.Models.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CourseRepository extends JpaRepository<Course , UUID> {
}
