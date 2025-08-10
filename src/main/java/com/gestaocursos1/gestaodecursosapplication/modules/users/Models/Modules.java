package com.gestaocursos1.gestaodecursosapplication.modules.users.Models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_modules")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Modules {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID module_id;

    @NotBlank
    @Length(min = 5, max=20)
    private String title;

    private UUID instructorId;

    @Column(name = "course_id")
    private UUID course_id;
    @ManyToOne
    @JoinColumn(name="course_id" , insertable = false , updatable = false)
    private Course course;

    @NotBlank
    @Length(min = 5 , max = 100)
    private String description;

    private int orderNumber;

    @CreationTimestamp
    private LocalDateTime created_at;
    @UpdateTimestamp
    private LocalDateTime updated_at;


}
