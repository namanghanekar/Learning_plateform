package com.example.learning_plateform.service;

import com.example.learning_plateform.dto.DashboardResponse;
import com.example.learning_plateform.entity.User;
import com.example.learning_plateform.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;

    public DashboardResponse getInstructorDashboard() {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User instructor = userRepository.findByEmail(email).orElseThrow();

        long totalCourses = courseRepository.findByInstructorId(instructor.getId()).size();

        long totalEnrollments = enrollmentRepository.findAll().stream()
                .filter(e -> e.getCourse().getInstructor().getId().equals(instructor.getId()))
                .count();

        return new DashboardResponse(totalCourses, totalEnrollments, instructor.getPoints());
    }

    public DashboardResponse getStudentDashboard() {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User student = userRepository.findByEmail(email).orElseThrow();

        long enrolledCourses = enrollmentRepository.findByStudentId(student.getId()).size();

        return new DashboardResponse(enrolledCourses, 0, student.getPoints());
    }
}