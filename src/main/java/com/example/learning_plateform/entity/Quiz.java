package com.example.learning_plateform.entity;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Getter @Setter
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ManyToOne
    private Course course;
}