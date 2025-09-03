// src/main/java/com/example/cms/controller/CourseRegistrationController.java
package com.example.cms.controller;

import com.example.cms.service.CourseRegistrationService;
import com.example.cms.web.dto.CourseRegistrationRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
public class CourseRegistrationController {

    @Autowired
    private CourseRegistrationService registrationService;

    @PostMapping("/register")
    public ResponseEntity<?> registerToCourse(@RequestBody CourseRegistrationRequest request) {
        try {
            registrationService.registerStudentToCourse(request);
            return ResponseEntity.ok("Student registered to course.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to register: " + e.getMessage());
        }
    }


}
