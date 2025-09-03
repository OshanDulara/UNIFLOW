// src/main/java/com/example/cms/controller/CourseRegistrationController.java
package com.example.cms.controller;

import com.example.cms.web.dto.RegisteredCourseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registrations")
public class RegisteredCoursesController {

    @GetMapping("/my-courses")
    public ResponseEntity<List<RegisteredCourseDto>> getMyRegisteredCourses(
            @RequestParam(defaultValue = "student@example.com") String studentEmail
    ) {
        // Dummy hardcoded list
        List<RegisteredCourseDto> courses = List.of(
                new RegisteredCourseDto("CS101", "Data Structures", 3, "A"),
                new RegisteredCourseDto("CS201", "Operating Systems", 3, "B"),
                new RegisteredCourseDto("CS301", "Databases", 3, "A-"),
                new RegisteredCourseDto("CS401", "Networking", 3, "B+")
        );

        return ResponseEntity.ok(courses);
    }
}
