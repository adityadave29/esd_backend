package com.coursereg.coursereg.repository;

import com.coursereg.coursereg.mapped.CourseSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import com.coursereg.coursereg.mapped.Course;
import java.util.List;

public interface CourseScheduleRepository extends JpaRepository<CourseSchedule, Long> {
    List<CourseSchedule> findByCourse(Course course);
}
