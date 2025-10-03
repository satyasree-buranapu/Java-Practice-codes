package com.hsbc.course;

public abstract class Course {
    String courseId;
    String courseName;
    String instructor;

    public Course(String courseId,String courseName,String instructor){
        this.courseId=courseId;
        this.courseName=courseName;
        this.instructor=instructor;
    }
    public abstract String getCourseInfo();
}

