package com.coursereg.coursereg.controller;

import com.coursereg.coursereg.mapped.Course;
import com.coursereg.coursereg.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin("*")
public class PrerequisiteController {

    @Autowired
    private CourseRepository courseRepository;

    @GetMapping({"/api/prerequisites/courses", "/api/prerequisites/courses/"})
    public List<Course> getAllCoursesForPrerequisite() {
        return courseRepository.findAll();
    }
}
