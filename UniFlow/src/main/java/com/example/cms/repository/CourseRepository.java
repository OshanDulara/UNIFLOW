package com.example.cms.repository;

import com.example.cms.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findBySubject_Code(String subjectCode);
}
