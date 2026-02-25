package com.example.learning_plateform.controller;

import com.example.learning_plateform.entity.Enrollment;
import com.example.learning_plateform.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping("/enroll/{courseId}")
    public Enrollment enroll(@PathVariable Long courseId) {
        return enrollmentService.enroll(courseId);
    }

    @PutMapping("/progress/{enrollmentId}")
    public Enrollment updateProgress(@PathVariable Long enrollmentId,
                                     @RequestParam int progress) {
        return enrollmentService.updateProgress(enrollmentId, progress);
    }

    @GetMapping("/my-courses")
    public List<Enrollment> myCourses() {
        return enrollmentService.getMyCourses();
    }
}