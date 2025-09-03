// src/main/java/com/example/cms/web/dto/RegisteredCourseDto.java
package com.example.cms.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegisteredCourseDto {
    private String code;
    private String title;
    private int credits;
    private String grade;
}
