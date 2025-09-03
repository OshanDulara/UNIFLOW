package com.example.cms.repository;

import com.example.cms.model.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StudentProfileRepository extends JpaRepository<StudentProfile, Long> {
    Optional<StudentProfile> findByUser_Id(Long userId);
    Optional<StudentProfile> findByRegNo(String regNo);
}
