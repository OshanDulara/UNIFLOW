// model/Subject.java
package com.example.cms.model;
import jakarta.persistence.*;
import lombok.*;
@Entity @Getter @Setter @NoArgsConstructor
public class Subject {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, unique=true, length=20) private String code;   // e.g., "CS"
    @Column(nullable=false, length=120) private String name;              // e.g., "Computer Science"
}
