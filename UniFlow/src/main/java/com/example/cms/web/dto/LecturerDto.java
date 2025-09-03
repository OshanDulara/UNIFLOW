// src/main/java/com/example/cms/web/dto/LecturerDto.java
package com.example.cms.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LecturerDto {
    private String name;
    private String email;
    private String subject;
}
