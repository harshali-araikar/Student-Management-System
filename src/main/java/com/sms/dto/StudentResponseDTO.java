package com.sms.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponseDTO {

    private Long id;

    private String name;

    private LocalDate dob;

    private String gender;

    private String studentCode;

    private String email;

    private String mobile;

    private String fatherName;

    private String motherName;

    private List<AddressDTO> addresses;
}