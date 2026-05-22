package com.sms.controller;

import com.sms.dto.CourseDTO;
import com.sms.dto.StudentRequestDTO;
import com.sms.dto.StudentResponseDTO;
import com.sms.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public StudentResponseDTO saveStudent(
            @RequestBody
            StudentRequestDTO request){

        return studentService
                .saveStudent(request);
    }

    @GetMapping("/search")
    public List<StudentResponseDTO>
    searchStudent(
            @RequestParam String name){

        return studentService
                .searchStudent(name);
    }

    @PutMapping("/{id}")
    public StudentResponseDTO
    updateStudent(
            @PathVariable Long id,
            @RequestBody
            StudentRequestDTO request){

        return studentService
                .updateStudent(id,
                        request);
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    public StudentResponseDTO
    assignCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId){

        return studentService
                .assignCourse(
                        studentId,
                        courseId);
    }

    @GetMapping("/{studentId}/courses")
    public List<CourseDTO>
    getCourses(
            @PathVariable Long studentId){

        return studentService
                .getStudentCourses(
                        studentId);
    }

    @DeleteMapping("/{studentId}/courses/{courseId}")
    public void removeCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId){

        studentService.removeCourse(
                studentId,
                courseId);
    }
}