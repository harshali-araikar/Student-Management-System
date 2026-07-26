package com.sms.service.impl;

import com.sms.entity.Course;
import com.sms.repository.CourseRepository;
import com.sms.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl
        implements CourseService {

    private final CourseRepository courseRepository;

    @Override
    public Course saveCourse(
            Course course) {

        return courseRepository.save(course);
    }
//added more methods
    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public void deleteCourse(Long id) {

        if (!courseRepository.existsById(id)) {
            throw new RuntimeException("Course not found with id : " + id);
        }

        courseRepository.deleteById(id);
    }
}