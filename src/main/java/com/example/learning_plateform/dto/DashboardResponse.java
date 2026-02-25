package com.example.learning_plateform.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DashboardResponse {

    private long totalCourses;        // For instructor
    private long totalEnrollments;    // For instructor
    private long totalPoints;         // Gamification
}