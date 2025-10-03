package com.hsbc.course;

public class DesignCourse extends Course{
    public DesignCourse(String courseId, String courseName, String instructor) {
        super(courseId, courseName, instructor);
    }

    @Override
    public String getCourseInfo() {
        return "courseId" +courseId +"courseName" +courseName+ "instructor" +instructor;
    }
}
