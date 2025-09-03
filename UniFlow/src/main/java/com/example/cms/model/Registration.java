package com.example.cms.model;

import com.example.cms.model.enums.Grade;
import com.example.cms.model.enums.Semester;
import com.example.cms.model.Course;
import com.example.cms.model.StudentProfile;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor
@Table(uniqueConstraints = @UniqueConstraint(
        columnNames = {"student_profile_id","course_id","semester","academicYear"}))
public class Registration {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false) @JoinColumn(name="student_profile_id")
    private StudentProfile student;

    @ManyToOne(optional=false) @JoinColumn(name="course_id")
    private Course course;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=10)
    private Semester semester;

    @Column(nullable=false, length=9)   // e.g. 2025/2026
    private String academicYear;

    @Enumerated(EnumType.STRING)
    @Column(length=2)
    private Grade grade;
}
