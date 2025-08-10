package com.gestaocursos1.gestaodecursosapplication.modules.users.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;
@Data
@Entity
@Table(name = "tb_course")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String title;
    private String description;


    private String role;

    @ManyToOne
    @JoinColumn(name = "instructor_id" , insertable = false , updatable = false)
    private Users instructor;

    @Column(name = "instructor_id")
    private UUID instructor_id;
}
