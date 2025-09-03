// src/main/java/com/example/cms/web/dto/CourseRegistrationRequest.java
package com.example.cms.web.dto;

import lombok.Data;

@Data
public class CourseRegistrationRequest {
    private Long courseId;
    private String studentEmail;  // Assuming email is the identifier of the logged-in student
}
