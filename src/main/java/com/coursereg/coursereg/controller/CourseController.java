package com.coursereg.coursereg.controller;

import com.coursereg.coursereg.mapped.Course;
import com.coursereg.coursereg.repository.CourseRepository;
import com.coursereg.coursereg.repository.CoursePrerequisiteRepository;
import com.coursereg.coursereg.repository.CourseScheduleRepository;
import com.coursereg.coursereg.repository.SpecialisationCourseRepository;
import com.coursereg.coursereg.mapped.CourseSchedule;
import com.coursereg.coursereg.mapped.CoursePrerequisite;
import com.coursereg.coursereg.mapped.SpecialisationCourse;
import com.coursereg.coursereg.dto.CourseDetailsResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin("*")
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private CoursePrerequisiteRepository coursePrerequisiteRepository;

    @Autowired
    private CourseScheduleRepository courseScheduleRepository;

    @Autowired
    private SpecialisationCourseRepository specialisationCourseRepository;

    @PostMapping({"/api/createcourse", "/api/createcourse/"})
    public ResponseEntity<?> createCourse(@RequestBody Course course) {
        if (course == null || course.getCourseCode() == null || course.getCourseCode().isBlank()) {
            return ResponseEntity.badRequest().body("courseCode is required");
        }

        if (courseRepository.findByCourseCode(course.getCourseCode()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Course code already exists");
        }

        Course saved = courseRepository.save(course);
        return ResponseEntity.ok(saved);
    }

    @GetMapping({"/api/getcourses", "/api/getcourses/"})
    List<CourseDetailsResponse> getCourses() {
        List<Course> courses = courseRepository.findAll();
        return courses.stream().map(course -> {
            List<String> prerequisiteNames = coursePrerequisiteRepository.findByCourse(course)
                .stream().map(CoursePrerequisite::getPrerequisite)
                .map(Course::getName)
                .collect(Collectors.toList());

            List<CourseSchedule> schedules = courseScheduleRepository.findByCourse(course);

            List<String> specialisationNames = specialisationCourseRepository.findByCourse(course)
                .stream().map(SpecialisationCourse::getSpecialisation)
                .map(s -> s.getName())
                .collect(Collectors.toList());

            CourseDetailsResponse dto = new CourseDetailsResponse();
            dto.setCourseId(course.getCourseId());
            dto.setCourseCode(course.getCourseCode());
            dto.setName(course.getName());
            dto.setDescription(course.getDescription());
            dto.setYear(course.getYear());
            dto.setTerm(course.getTerm());
            dto.setFaculty(course.getFaculty());
            dto.setCredits(course.getCredits());
            dto.setCapacity(course.getCapacity());
            dto.setPrerequisites(prerequisiteNames);
            dto.setSchedules(schedules);
            dto.setSpecialisations(specialisationNames);
            return dto;
        }).collect(Collectors.toList());
    }

    @GetMapping({"/api/getcourses/details", "/api/getcourses/details/"})
    List<CourseDetailsResponse> getCourseDetails() {
        List<Course> courses = courseRepository.findAll();
        return courses.stream().map(course -> {
            List<String> prerequisiteNames = coursePrerequisiteRepository.findByCourse(course)
                .stream().map(CoursePrerequisite::getPrerequisite)
                .map(Course::getName)
                .collect(Collectors.toList());

            List<CourseSchedule> schedules = courseScheduleRepository.findByCourse(course);

            List<String> specialisationNames = specialisationCourseRepository.findByCourse(course)
                .stream().map(SpecialisationCourse::getSpecialisation)
                .map(s -> s.getName())
                .collect(Collectors.toList());

            CourseDetailsResponse dto = new CourseDetailsResponse();
            dto.setCourseId(course.getCourseId());
            dto.setCourseCode(course.getCourseCode());
            dto.setName(course.getName());
            dto.setDescription(course.getDescription());
            dto.setYear(course.getYear());
            dto.setTerm(course.getTerm());
            dto.setFaculty(course.getFaculty());
            dto.setCredits(course.getCredits());
            dto.setCapacity(course.getCapacity());
            dto.setPrerequisites(prerequisiteNames);
            dto.setSchedules(schedules);
            dto.setSpecialisations(specialisationNames);
            return dto;
        }).collect(Collectors.toList());
    }
}
