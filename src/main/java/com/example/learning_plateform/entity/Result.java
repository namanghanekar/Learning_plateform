package com.example.learning_plateform.entity;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Getter @Setter
public class Result {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User student;

    @ManyToOne
    private Quiz quiz;

    private int score;
}
