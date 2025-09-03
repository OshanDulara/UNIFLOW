// src/main/java/com/example/cms/controller/LecturerController.java
package com.example.cms.controller;

import com.example.cms.web.dto.LecturerDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/my-lecturers")
public class LecturerController {

    @GetMapping
    public List<LecturerDto> getLecturers() {
        // Dummy list of lecturers
        return List.of(
                new LecturerDto("Dr. Alice Johnson", "alice@uni.edu", "Database Systems"),
                new LecturerDto("Prof. Mark Lee", "mark.lee@uni.edu", "Operating Systems"),
                new LecturerDto("Dr. Sara Kim", "sara.kim@uni.edu", "Software Engineering")
        );
    }
}
