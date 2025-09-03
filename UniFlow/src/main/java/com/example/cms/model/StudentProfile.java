// src/main/java/com/example/cms/model/StudentProfile.java
package com.example.cms.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

import com.example.cms.model.User; // ✅ required import

@Entity
@Getter @Setter @NoArgsConstructor
public class StudentProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional=false)
    @JoinColumn(name="user_id", unique=true)
    private User user; // ✅ now it will work

    @Column(nullable=false, unique=true, length=30)
    private String regNo;

    private LocalDate enrolledAt;
}
