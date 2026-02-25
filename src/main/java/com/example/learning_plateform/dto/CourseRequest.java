package com.example.learning_plateform.dto;

import lombok.Data;

@Data
public class CourseRequest {

    private String title;
    private String description;
    private String videoUrl;
}