package com.sms.service;

import com.sms.dto.CourseDTO;
import com.sms.dto.StudentRequestDTO;
import com.sms.dto.StudentResponseDTO;

import java.util.List;

public interface StudentService {

    StudentResponseDTO saveStudent(
            StudentRequestDTO request);

    List<StudentResponseDTO> searchStudent(
            String name);

    StudentResponseDTO assignCourse(
            Long studentId,
            Long courseId);

    List<CourseDTO> getStudentCourses(
            Long studentId);

    void removeCourse(
            Long studentId,
            Long courseId);

    StudentResponseDTO updateStudent(
            Long id,
            StudentRequestDTO request);
}