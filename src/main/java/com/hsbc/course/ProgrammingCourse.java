package com.hsbc.course;

public class ProgrammingCourse extends  Course{
    public ProgrammingCourse(String courseId, String courseName, String instructor) {
        super(courseId, courseName, instructor);
    }

    @Override
    public String getCourseInfo() {
        return "courseId" +courseId +"courseName" +courseName+ "instructor" +instructor;
    }
}
