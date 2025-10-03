package com.hsbc.course;

import java.util.Iterator;
import java.util.List;

public class Run {
    public static void main(String[] args) {
        Course course=new DesignCourse("120","Java","Satya");
        MapList mapList=new MapList();
        mapList.addcourse("Satya",course);
        Course course1=new DesignCourse("121","Maths","Madhavi");
        mapList.addcourse("Madhavi",course1);
        List<Course> b=mapList.getcourse("Satya");
        Iterator<Course> c=b.iterator();
        while (c.hasNext()){
            //c.next();
            Course c1=c.next();
            System.out.println(c1.getCourseInfo());

        }

    }
}
