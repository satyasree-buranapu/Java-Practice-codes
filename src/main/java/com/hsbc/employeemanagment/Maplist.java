package com.hsbc.employeemanagment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Maplist {
    Map<String, List<Employee>> mapname=new HashMap<>();
    public void adddepatmentname(String departmentname, Employee employee){
        List<Employee> a=new ArrayList<>();
        a.add(employee);
        mapname.put(departmentname,a);
    }
    public List<Employee> List_of_employees(String departmentname){
        return mapname.get(departmentname);

    }

}

