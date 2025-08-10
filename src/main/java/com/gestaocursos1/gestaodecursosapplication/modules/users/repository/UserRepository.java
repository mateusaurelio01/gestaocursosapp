package com.gestaocursos1.gestaodecursosapplication.modules.users.repository;

import com.gestaocursos1.gestaodecursosapplication.modules.users.Models.Users;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<Users , UUID> {

    Optional<Users>findByEmail(String email);
}
