package com.sms.service.impl;

import com.sms.entity.Course;
import com.sms.repository.CourseRepository;
import com.sms.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
}