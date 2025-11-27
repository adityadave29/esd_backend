package com.coursereg.coursereg.repository;

import com.coursereg.coursereg.mapped.SpecialisationCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.coursereg.coursereg.mapped.Course;

public interface SpecialisationCourseRepository extends JpaRepository<SpecialisationCourse, Long> {
    List<SpecialisationCourse> findBySpecialisation_Code(String code);
    List<SpecialisationCourse> findByCourse(Course course);
}
