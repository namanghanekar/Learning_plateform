package com.example.learning_plateform.controller;

import com.example.learning_plateform.dto.DashboardResponse;
import com.example.learning_plateform.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/instructor/dashboard")
    public DashboardResponse instructorDashboard() {
        return dashboardService.getInstructorDashboard();
    }

    @GetMapping("/student/dashboard")
    public DashboardResponse studentDashboard() {
        return dashboardService.getStudentDashboard();
    }
}