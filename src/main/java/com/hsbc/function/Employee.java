package com.hsbc.function;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class Employee {
   String name;
   String department;

    public Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", department='" + department + '\'' +
                '}';
    }

    public static void main(String[] args) {
        List<Employee> employee = new ArrayList<>();
        employee.add(new Employee("Satya","1"));
        employee.add(new Employee("Shubham","1"));
        employee.add(new Employee("Madhavi","2"));
        employee.add((new Employee("Krishna D","2")));
        Map<String,List<Employee>> map1=new ConcurrentHashMap<>();
        employee.forEach(employee1 -> {
            if(map1.containsKey(employee1.department)){
                List<Employee>l=map1.get(employee1.department);
                l.add(employee1);
                map1.put(employee1.department, l);
            }
            else {
                List<Employee> l1=new ArrayList<>();
                l1.add(employee1);
                map1.put(employee1.department, l1);
            }
        });

        map1.forEach((s, employees) -> {
            System.out.println(s);
            System.out.println(employees);
        });

        Map<String, List<Employee>> map3 = employee.stream().collect(Collectors.groupingBy(employee1 -> employee1.getDepartment()));



//        employee.stream().filter(employee1 -> {
//            return employee1.getDepartment().equals("1");
//
//        }).forEach(employee1 -> {
//            System.out.println(employee1);
//        });


    }
}
