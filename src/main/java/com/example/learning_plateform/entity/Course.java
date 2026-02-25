package com.example.learning_plateform.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String videoUrl;

    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private User instructor;
}