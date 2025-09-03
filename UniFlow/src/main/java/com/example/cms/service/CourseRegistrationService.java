package com.example.cms.service;

import com.example.cms.model.Course;
import com.example.cms.model.User;
import com.example.cms.repository.CourseRepository;
import com.example.cms.repository.UserRepository;
import com.example.cms.web.dto.CourseRegistrationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseRegistrationService {
    private final CourseRepository courseRepo;
    private final UserRepository userRepo;

    public void registerStudentToCourse(CourseRegistrationRequest req) {
        Course course = courseRepo.findById(req.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        User student = userRepo.findByEmail(req.getStudentEmail())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Avoid duplicates
        if (!student.getCourses().contains(course)) {
            student.getCourses().add(course);
            userRepo.save(student);
        }
    }
}
