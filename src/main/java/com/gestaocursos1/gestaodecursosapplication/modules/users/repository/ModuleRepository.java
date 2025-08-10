package com.gestaocursos1.gestaodecursosapplication.modules.users.repository;

import com.gestaocursos1.gestaodecursosapplication.modules.users.Models.Modules;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ModuleRepository extends JpaRepository<Modules , UUID> {
    Optional<Modules>findByCourseIdAndOrderNumber(UUID course_id,int order_number);
    Optional<Modules>findByTitle(String title);
}
