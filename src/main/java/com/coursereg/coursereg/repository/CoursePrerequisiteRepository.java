package com.coursereg.coursereg.repository;

import com.coursereg.coursereg.mapped.CoursePrerequisite;
import com.coursereg.coursereg.mapped.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CoursePrerequisiteRepository extends JpaRepository<CoursePrerequisite, Long> {
    List<CoursePrerequisite> findByCourse(Course course);
}
