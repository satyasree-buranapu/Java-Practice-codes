package com.hsbc.comparable;

import java.util.*;

public class Run {
    public static void main(String[] args) {
        Employee employee=new Employee(3,"Madhavi",100);
        List<Employee> employees=new ArrayList<>();
        employees.add(employee);

        Employee employee1=new Employee(6,"Satya",200);
        employees.add(employee1);

        Employee employee2=new Employee(4,"Shubham",300);
        employees.add(employee2);

        Employee employee3=new Employee(8,"Nikhitha",400);
        employees.add(employee3);

        Collections.sort(employees);

        Iterator<Employee> a=employees.iterator();
        while(a.hasNext()){
            Employee e=a.next();
            System.out.println(e);

        }
    }
}
