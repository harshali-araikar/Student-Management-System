package com.sms.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CourseDTO {

    private Long id;

    private String courseName;

    private String description;

    private String courseType;

    private String duration;

    private String topics;
}