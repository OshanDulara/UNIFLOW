// src/main/java/com/example/cms/controller/MyCoursesController.java
package com.example.cms.controller;

import com.example.cms.model.Course;
import com.example.cms.model.Subject;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/my-courses")
public class MyCoursesController {

    @GetMapping
    public List<Course> getMyCourses() {
        Subject subject = new Subject();
        subject.setId(1L);
        subject.setCode("CSCI");
        subject.setName("Computer Science");

        Course c1 = new Course();
        c1.setId(1L);
        c1.setCode("CS101");
        c1.setTitle("Data Structures");
        c1.setCredits(3);
        c1.setSubject(subject);

        Course c2 = new Course();
        c2.setId(2L);
        c2.setCode("CS102");
        c2.setTitle("Operating Systems");
        c2.setCredits(4);
        c2.setSubject(subject);

        Course c3 = new Course();
        c3.setId(3L);
        c3.setCode("CS134");
        c3.setTitle("Autonomous Robotics");
        c3.setCredits(4);
        c3.setSubject(subject);

        Course c4 = new Course();
        c4.setId(2L);
        c4.setCode("CS453");
        c4.setTitle("Enterprise Application");
        c4.setCredits(4);
        c4.setSubject(subject);

        return List.of(c1, c2,c3,c4);
    }
}
