package com.sms.mapper;

import com.sms.dto.AddressDTO;
import com.sms.dto.StudentResponseDTO;
import com.sms.entity.Address;
import com.sms.entity.Student;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentMapperTest {

    @Test
    void testToDTO() {

        // Arrange
        Student student = new Student();

        student.setId(1L);
        student.setName("Yash Parate");
        student.setDob(LocalDate.of(2000, 1, 1));
        student.setGender("Male");
        student.setStudentCode("ST001");
        student.setEmail("yash@gmail.com");
        student.setMobile("9999999999");
        student.setFatherName("Ramesh Parate");
        student.setMotherName("Sunita Parate");

        Address address = new Address();
        address.setId(101L);
        address.setType("PERMANENT");
        address.setCity("Pune");
        address.setState("Maharashtra");
        address.setPincode("411001");

        student.setAddresses(List.of(address));

        // Act
        StudentResponseDTO dto =
                StudentMapper.toDTO(student);

        // Assert
        assertNotNull(dto);

        assertEquals(1L, dto.getId());
        assertEquals("Yash Parate", dto.getName());
        assertEquals(LocalDate.of(2000, 1, 1), dto.getDob());
        assertEquals("Male", dto.getGender());
        assertEquals("ST001", dto.getStudentCode());
        assertEquals("yash@gmail.com", dto.getEmail());
        assertEquals("9999999999", dto.getMobile());
        assertEquals("Ramesh Parate", dto.getFatherName());
        assertEquals("Sunita Parate", dto.getMotherName());

        assertNotNull(dto.getAddresses());
        assertEquals(1, dto.getAddresses().size());

        AddressDTO addressDTO =
                dto.getAddresses().get(0);

        assertEquals(101L, addressDTO.getId());
        assertEquals("PERMANENT", addressDTO.getType());
        assertEquals("Pune", addressDTO.getCity());
        assertEquals("Maharashtra", addressDTO.getState());
        assertEquals("411001", addressDTO.getPincode());
    }

    @Test
    void testToAddressDTO() {

        // Arrange
        Address address = new Address();

        address.setId(1L);
        address.setType("CURRENT");
        address.setCity("Mumbai");
        address.setState("Maharashtra");
        address.setPincode("400001");

        // Act
        AddressDTO dto =
                StudentMapper.toAddressDTO(address);

        // Assert
        assertNotNull(dto);

        assertEquals(1L, dto.getId());
        assertEquals("CURRENT", dto.getType());
        assertEquals("Mumbai", dto.getCity());
        assertEquals("Maharashtra", dto.getState());
        assertEquals("400001", dto.getPincode());
    }

    @Test
    void testToDTO_WhenAddressIsNull() {

        // Arrange
        Student student = new Student();

        student.setId(2L);
        student.setName("Neha Patil");
        student.setAddresses(null);

        // Act
        StudentResponseDTO dto =
                StudentMapper.toDTO(student);

        // Assert
        assertNotNull(dto);

        assertEquals(2L, dto.getId());
        assertEquals("Neha Patil", dto.getName());
        assertNull(dto.getAddresses());
    }
}