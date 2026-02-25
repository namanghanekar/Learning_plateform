package com.example.learning_plateform.controller;

import com.example.learning_plateform.dto.ApiResponse;
import com.example.learning_plateform.dto.CourseRequest;
import com.example.learning_plateform.entity.Course;
import com.example.learning_plateform.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    // Instructor creates course
    @PostMapping("/instructor/courses")
    public Course createCourse(@RequestBody CourseRequest request) {
        return courseService.createCourse(request);
    }

    // Public fetch all courses
    @GetMapping("/courses")
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/courses/{id}")
    public Course getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id);
    }

    @DeleteMapping("/instructor/courses/{id}")
    public ApiResponse deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return new ApiResponse(true, "Course Deleted Successfully");
    }
}