package com.sms.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequestDTO {

    @NotBlank(message = "Name is required")
    private String name;

    private LocalDate dob;

    @NotBlank(message = "Gender is required")
    private String gender;

    @NotBlank(message = "Student Code is required")
    private String studentCode;

    @Email(message = "Invalid Email")
    private String email;

    private String mobile;

    private String fatherName;

    private String motherName;

    private List<AddressDTO> addresses;
}