package com.sms.controller;

import com.sms.entity.Course;
import com.sms.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public Course saveCourse(
            @RequestBody Course course){

        return courseService
                .saveCourse(course);
    }


    @GetMapping
    public List<Course> getAllCourses() {

        return courseService.getAllCourses();
    }

    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id) {

        courseService.deleteCourse(id);

        return "Course deleted successfully.";
    }
}