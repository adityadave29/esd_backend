package com.coursereg.coursereg.dto;

import java.util.List;

public class PrerequisiteCreateRequest {
    private String courseCode;
    private List<String> prerequisites;

    public PrerequisiteCreateRequest() {}

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public List<String> getPrerequisites() {
        return prerequisites;
    }

    public void setPrerequisites(List<String> prerequisites) {
        this.prerequisites = prerequisites;
    }
}
