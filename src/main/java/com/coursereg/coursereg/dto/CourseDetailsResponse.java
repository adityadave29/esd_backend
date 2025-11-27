package com.coursereg.coursereg.dto;

import com.coursereg.coursereg.mapped.CourseSchedule;
import java.util.List;

public class CourseDetailsResponse {
    private Long courseId;
    private String courseCode;
    private String name;
    private String description;
    private Integer year;
    private String term;
    private String faculty;
    private Integer credits;
    private Integer capacity;

    private List<String> prerequisites; // prerequisite course names
    private List<CourseSchedule> schedules; // schedule entries
    private List<String> specialisations; // specialisation names

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public String getTerm() { return term; }
    public void setTerm(String term) { this.term = term; }

    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) { this.faculty = faculty; }

    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public List<String> getPrerequisites() { return prerequisites; }
    public void setPrerequisites(List<String> prerequisites) { this.prerequisites = prerequisites; }

    public List<CourseSchedule> getSchedules() { return schedules; }
    public void setSchedules(List<CourseSchedule> schedules) { this.schedules = schedules; }

    public List<String> getSpecialisations() { return specialisations; }
    public void setSpecialisations(List<String> specialisations) { this.specialisations = specialisations; }
}
