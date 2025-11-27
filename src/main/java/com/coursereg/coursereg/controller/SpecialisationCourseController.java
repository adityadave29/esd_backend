package com.coursereg.coursereg.controller;

import com.coursereg.coursereg.mapped.SpecialisationCourse;
import com.coursereg.coursereg.repository.SpecialisationCourseRepository;
import com.coursereg.coursereg.dto.SpecialisationCourseCreateRequest;
import com.coursereg.coursereg.mapped.Specialisation;
import com.coursereg.coursereg.mapped.Course;
import com.coursereg.coursereg.repository.SpecialisationRepository;
import com.coursereg.coursereg.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin("*")
public class SpecialisationCourseController {

    @Autowired
    private SpecialisationCourseRepository specialisationCourseRepository;

    @Autowired
    private SpecialisationRepository specialisationRepository;

    @Autowired
    private CourseRepository courseRepository;

    @PostMapping({"/api/specialisation-course", "/api/specialisation-course/"})
    public SpecialisationCourse createSpecialisationCourse(@RequestBody SpecialisationCourse sc) {
        return specialisationCourseRepository.save(sc);
    }

    @PostMapping({"/api/specialisation-course/by-codes", "/api/specialisation-course/by-codes/"})
    public SpecialisationCourse createByCodes(@RequestBody SpecialisationCourseCreateRequest request) {
        if (request == null || request.getSpecialisationCode() == null || request.getCourseCode() == null) {
            return null;
        }

        Optional<Specialisation> maybeSpec = specialisationRepository.findByCode(request.getSpecialisationCode());
        Optional<Course> maybeCourse = courseRepository.findByCourseCode(request.getCourseCode());

        if (maybeSpec.isEmpty() || maybeCourse.isEmpty()) {
            return null;
        }

        SpecialisationCourse sc = new SpecialisationCourse();
        sc.setSpecialisation(maybeSpec.get());
        sc.setCourse(maybeCourse.get());
        return specialisationCourseRepository.save(sc);
    }

    @GetMapping({"/api/specialisation-course", "/api/specialisation-course/"})
    public List<SpecialisationCourse> getAllLinks() {
        return specialisationCourseRepository.findAll();
    }

    @GetMapping({"/api/specialisation-course/by-code/{code}", "/api/specialisation-course/by-code/{code}/"})
    public List<Course> getCoursesBySpecialisationCode(@PathVariable("code") String code) {
        List<SpecialisationCourse> links = specialisationCourseRepository.findBySpecialisation_Code(code);
        return links.stream().map(SpecialisationCourse::getCourse).collect(Collectors.toList());
    }
}
