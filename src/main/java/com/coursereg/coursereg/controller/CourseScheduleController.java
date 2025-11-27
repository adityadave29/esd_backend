package com.coursereg.coursereg.controller;

import com.coursereg.coursereg.mapped.CourseSchedule;
import com.coursereg.coursereg.repository.CourseScheduleRepository;
import com.coursereg.coursereg.repository.CourseRepository;
import com.coursereg.coursereg.mapped.Course;
import com.coursereg.coursereg.dto.CourseScheduleCreateRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Optional;
import java.util.LinkedHashMap;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@RestController
@CrossOrigin("*")
public class CourseScheduleController {

    @Autowired
    private CourseScheduleRepository courseScheduleRepository;

    @Autowired
    private CourseRepository courseRepository;

    @GetMapping({"/api/course-schedule", "/api/course-schedule/"})
    public List<CourseSchedule> getAllSchedules() {
        return courseScheduleRepository.findAll();
    }

    @PostMapping({"/api/course-schedule", "/api/course-schedule/"})
    public ResponseEntity<?> createSchedule(@RequestBody CourseSchedule schedule) {
        if (schedule == null || schedule.getCourse() == null || schedule.getCourse().getCourseId() == null) {
            return ResponseEntity.badRequest().body("course.courseId is required");
        }
        Optional<Course> maybe = courseRepository.findById(schedule.getCourse().getCourseId());
        if (maybe.isEmpty()) return ResponseEntity.badRequest().body("Course not found");
        if (schedule.getEndTime() == null && schedule.getTime() != null) {
            schedule.setEndTime(schedule.getTime().plusMinutes(90));
        }
        schedule.setCourse(maybe.get());
        return ResponseEntity.ok(courseScheduleRepository.save(schedule));
    }

    @PostMapping({"/api/course-schedule/by-course-id", "/api/course-schedule/by-course-id/"})
    public ResponseEntity<?> createScheduleByCourseId(@RequestBody CourseScheduleCreateRequest req) {
        if (req == null || req.getCourseId() == null) {
            return ResponseEntity.badRequest().body("courseId is required");
        }

        Optional<Course> maybeCourse = courseRepository.findById(req.getCourseId());
        if (maybeCourse.isEmpty()) {
            return ResponseEntity.badRequest().body("Course not found");
        }

        CourseSchedule schedule = new CourseSchedule();
        schedule.setCourse(maybeCourse.get());
        schedule.setDay(req.getDay());

        if (req.getTime() != null) {
            LocalTime t = parseTime(req.getTime());
            if (t == null) return ResponseEntity.badRequest().body("Invalid time format. Use HH:mm or HH:mm:ss");
            schedule.setTime(t);
        }

        if (req.getEndTime() != null) {
            LocalTime et = parseTime(req.getEndTime());
            if (et == null) return ResponseEntity.badRequest().body("Invalid endTime format. Use HH:mm or HH:mm:ss");
            schedule.setEndTime(et);
        } else if (schedule.getTime() != null) {
            schedule.setEndTime(schedule.getTime().plusMinutes(90));
        }
        schedule.setBuilding(req.getBuilding());
        schedule.setRoom(req.getRoom());
        return ResponseEntity.ok(courseScheduleRepository.save(schedule));
    }

    private LocalTime parseTime(String s) {
        try { return LocalTime.parse(s, DateTimeFormatter.ofPattern("HH:mm")); } catch (DateTimeParseException ignored) {}
        try { return LocalTime.parse(s, DateTimeFormatter.ofPattern("HH:mm:ss")); } catch (DateTimeParseException ignored) {}
        try { return LocalTime.parse(s); } catch (DateTimeParseException ignored) {}
        return null;
    }

    @PostMapping({"/api/course-schedule/bulk", "/api/course-schedule/bulk/"})
    public ResponseEntity<?> createSchedulesBulk(@RequestBody List<CourseScheduleCreateRequest> reqs) {
        if (reqs == null || reqs.isEmpty()) {
            return ResponseEntity.badRequest().body("At least one schedule is required");
        }

        Map<Long, Course> courseCache = new HashMap<>();
        List<CourseSchedule> toSave = new ArrayList<>();
        List<Map<String, Object>> errors = new ArrayList<>();

        int index = 0;
        for (CourseScheduleCreateRequest req : reqs) {
            Map<String, Object> context = new LinkedHashMap<>();
            context.put("index", index++);
            try {
                if (req == null || req.getCourseId() == null) {
                    context.put("error", "courseId is required");
                    errors.add(context);
                    continue;
                }

                Course course = courseCache.get(req.getCourseId());
                if (course == null) {
                    Optional<Course> maybeCourse = courseRepository.findById(req.getCourseId());
                    if (maybeCourse.isEmpty()) {
                        context.put("error", "Course not found: " + req.getCourseId());
                        errors.add(context);
                        continue;
                    }
                    course = maybeCourse.get();
                    courseCache.put(req.getCourseId(), course);
                }

                CourseSchedule schedule = new CourseSchedule();
                schedule.setCourse(course);
                schedule.setDay(req.getDay());

                if (req.getTime() != null) {
                    LocalTime t = parseTime(req.getTime());
                    if (t == null) {
                        context.put("error", "Invalid time format. Use HH:mm or HH:mm:ss");
                        errors.add(context);
                        continue;
                    }
                    schedule.setTime(t);
                }

                if (req.getEndTime() != null) {
                    LocalTime et = parseTime(req.getEndTime());
                    if (et == null) {
                        context.put("error", "Invalid endTime format. Use HH:mm or HH:mm:ss");
                        errors.add(context);
                        continue;
                    }
                    schedule.setEndTime(et);
                } else if (schedule.getTime() != null) {
                    schedule.setEndTime(schedule.getTime().plusMinutes(90));
                }

                schedule.setBuilding(req.getBuilding());
                schedule.setRoom(req.getRoom());
                toSave.add(schedule);
            } catch (Exception ex) {
                context.put("error", ex.getMessage());
                errors.add(context);
            }
        }

        List<CourseSchedule> saved = toSave.isEmpty() ? List.of() : courseScheduleRepository.saveAll(toSave);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("savedCount", saved.size());
        result.put("saved", saved);
        result.put("errors", errors);
        return ResponseEntity.ok(result);
    }

    @GetMapping({"/api/course-schedule/by-course-id/{courseId}", "/api/course-schedule/by-course-id/{courseId}/"})
    public ResponseEntity<?> getSchedulesByCourseId(@org.springframework.web.bind.annotation.PathVariable("courseId") Long courseId) {
        if (courseId == null) return ResponseEntity.badRequest().body("courseId is required");
        Optional<Course> maybe = courseRepository.findById(courseId);
        if (maybe.isEmpty()) return ResponseEntity.badRequest().body("Course not found");
        return ResponseEntity.ok(courseScheduleRepository.findByCourse(maybe.get()));
    }
}
