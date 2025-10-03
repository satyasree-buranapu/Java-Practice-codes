package com.hsbc.course;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapList {
    Map<String, List<Course>> courseMap=new HashMap<>();
    public void addcourse(String instructor,Course course){
        List<Course> a=new ArrayList<>();
        a.add(course);
        courseMap.put(instructor,a);

    }
    public List<Course> getcourse(String instructor){
        return courseMap.get(instructor);

    }
}
