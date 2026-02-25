package com.example.learning_plateform.service;

import com.example.learning_plateform.entity.*;
import com.example.learning_plateform.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public Enrollment enroll(Long courseId) {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User student = userRepository.findByEmail(email).orElseThrow();

        Course course = courseRepository.findById(courseId).orElseThrow();

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setProgress(0);

        return enrollmentRepository.save(enrollment);
    }

    public Enrollment updateProgress(Long enrollmentId, int progress) {

        Enrollment enrollment = enrollmentRepository.findById(enrollmentId).orElseThrow();
        enrollment.setProgress(progress);

        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getMyCourses() {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User student = userRepository.findByEmail(email).orElseThrow();

        return enrollmentRepository.findByStudentId(student.getId());
    }
}