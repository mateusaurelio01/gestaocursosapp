package com.gestaocursos1.gestaodecursosapplication.modules.users.DTOs;

import lombok.Data;

import java.util.UUID;

@Data
public class CourseDTO {
    private String title;
    private String description;
    private UUID instructor_id;
    private String role;

}
