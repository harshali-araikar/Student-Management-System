package com.sms.mapper;

import com.sms.dto.*;
import com.sms.entity.Address;
import com.sms.entity.Student;

import java.util.List;
import java.util.stream.Collectors;

public class StudentMapper {

    public static StudentResponseDTO toDTO(Student student){

        StudentResponseDTO dto =
                new StudentResponseDTO();

        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setDob(student.getDob());
        dto.setGender(student.getGender());
        dto.setStudentCode(student.getStudentCode());
        dto.setEmail(student.getEmail());
        dto.setMobile(student.getMobile());
        dto.setFatherName(student.getFatherName());
        dto.setMotherName(student.getMotherName());

        if(student.getAddresses()!=null){

            List<AddressDTO> addressDTOS =
                    student.getAddresses()
                            .stream()
                            .map(StudentMapper::toAddressDTO)
                            .collect(Collectors.toList());

            dto.setAddresses(addressDTOS);
        }

        return dto;
    }

    public static AddressDTO toAddressDTO(
            Address address){

        return new AddressDTO(
                address.getId(),
                address.getType(),
                address.getCity(),
                address.getState(),
                address.getPincode()
        );
    }
}