package com.sms.service.impl;

import com.sms.dto.*;
import com.sms.entity.Address;
import com.sms.entity.Course;
import com.sms.entity.Student;
import com.sms.mapper.StudentMapper;
import com.sms.repository.CourseRepository;
import com.sms.repository.StudentRepository;
import com.sms.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl
        implements StudentService {

    private final StudentRepository studentRepository;

    private final CourseRepository courseRepository;

    @Override
    public StudentResponseDTO saveStudent(
            StudentRequestDTO request) {

        Student student = new Student();

        student.setName(request.getName());
        student.setDob(request.getDob());
        student.setGender(request.getGender());
        student.setStudentCode(request.getStudentCode());
        student.setEmail(request.getEmail());
        student.setMobile(request.getMobile());
        student.setFatherName(request.getFatherName());
        student.setMotherName(request.getMotherName());

        if(request.getAddresses()!=null){

            List<Address> addresses =
                    request.getAddresses()
                            .stream()
                            .map(dto -> {

                                Address address =
                                        new Address();

                                address.setType(dto.getType());
                                address.setCity(dto.getCity());
                                address.setState(dto.getState());
                                address.setPincode(dto.getPincode());

                                address.setStudent(student);

                                return address;

                            }).collect(Collectors.toList());

            student.setAddresses(addresses);
        }

        Student savedStudent =
                studentRepository.save(student);

        return StudentMapper.toDTO(savedStudent);
    }

    @Override
    public List<StudentResponseDTO> searchStudent(
            String name) {

        return studentRepository
                .findByNameContainingIgnoreCase(name)
                .stream()
                .map(StudentMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public StudentResponseDTO assignCourse(
            Long studentId,
            Long courseId) {

        Student student =
                studentRepository.findById(studentId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Student not found"));

        Course course =
                courseRepository.findById(courseId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Course not found"));

        student.getCourses().add(course);

        Student updatedStudent =
                studentRepository.save(student);

        return StudentMapper.toDTO(updatedStudent);
    }

    @Override
    public List<CourseDTO> getStudentCourses(
            Long studentId) {

        Student student =
                studentRepository.findById(studentId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Student not found"));

        return student.getCourses()
                .stream()
                .map(course ->
                        new CourseDTO(
                                course.getId(),
                                course.getCourseName(),
                                course.getDescription(),
                                course.getCourseType(),
                                course.getDuration(),
                                course.getTopics()))
                .collect(Collectors.toList());
    }

    @Override
    public void removeCourse(
            Long studentId,
            Long courseId) {

        Student student =
                studentRepository.findById(studentId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Student not found"));

        Course course =
                courseRepository.findById(courseId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Course not found"));

        student.getCourses().remove(course);

        studentRepository.save(student);
    }

    @Override
    public StudentResponseDTO updateStudent(
            Long id,
            StudentRequestDTO request) {

        Student student =
                studentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Student not found"));

        student.setEmail(request.getEmail());
        student.setMobile(request.getMobile());
        student.setFatherName(request.getFatherName());
        student.setMotherName(request.getMotherName());

        Student updatedStudent =
                studentRepository.save(student);

        return StudentMapper.toDTO(updatedStudent);
    }
}