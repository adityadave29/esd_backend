package com.coursereg.coursereg.controller;

import com.coursereg.coursereg.mapped.CoursePrerequisite;
import com.coursereg.coursereg.repository.CoursePrerequisiteRepository;
import com.coursereg.coursereg.dto.PrerequisiteCreateRequest;
import com.coursereg.coursereg.mapped.Course;
import com.coursereg.coursereg.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin("*")
public class CoursePrerequisiteController {

    @Autowired
    private CoursePrerequisiteRepository coursePrerequisiteRepository;

    @Autowired
    private CourseRepository courseRepository;

    @PostMapping({"/api/course-prerequisites", "/api/course-prerequisites/"})
    public CoursePrerequisite createCoursePrerequisite(@RequestBody CoursePrerequisite cp) {
        return coursePrerequisiteRepository.save(cp);
    }

    @PostMapping({"/api/course-prerequisites/by-codes", "/api/course-prerequisites/by-codes/"})
    public List<CoursePrerequisite> createCoursePrerequisitesByCodes(@RequestBody PrerequisiteCreateRequest request) {
        List<CoursePrerequisite> created = new ArrayList<>();

        if (request == null || request.getCourseCode() == null || request.getPrerequisites() == null) {
            return created;
        }

        Optional<Course> maybeCourse = courseRepository.findByCourseCode(request.getCourseCode());
        if (maybeCourse.isEmpty()) {
            return created;
        }

        Course targetCourse = maybeCourse.get();

        for (String preqCode : request.getPrerequisites()) {
            if (preqCode == null || preqCode.isBlank()) continue;
            Optional<Course> maybePreq = courseRepository.findByCourseCode(preqCode);
            if (maybePreq.isEmpty()) continue;

            CoursePrerequisite cp = new CoursePrerequisite();
            cp.setCourse(targetCourse);
            cp.setPrerequisite(maybePreq.get());
            // description intentionally omitted per requirement
            created.add(coursePrerequisiteRepository.save(cp));
        }

        return created;
    }
}
