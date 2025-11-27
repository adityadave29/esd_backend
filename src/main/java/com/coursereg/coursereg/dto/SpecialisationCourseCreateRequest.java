package com.coursereg.coursereg.dto;

public class SpecialisationCourseCreateRequest {
    private String specialisationCode;
    private String courseCode;

    public SpecialisationCourseCreateRequest() {}

    public String getSpecialisationCode() {
        return specialisationCode;
    }

    public void setSpecialisationCode(String specialisationCode) {
        this.specialisationCode = specialisationCode;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }
}
