// src/main/java/com/example/cms/controller/CourseController.java
package com.example.cms.controller;

import com.example.cms.model.Course;
import com.example.cms.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseRepository courseRepo;

    @GetMapping
    public List<Course> getAllCourses() {
        return courseRepo.findAll();  // Returns a JSON array of all courses
    }
}
