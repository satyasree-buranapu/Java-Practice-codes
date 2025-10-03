package com.hsbc.comparator;

import java.util.*;

public class Run {
    public static void main(String[] args) {
        Employee employee=new Employee(1,"Satya",12345);
        List<Employee> employees=new ArrayList<>();
        employees.add(employee);

       Employee employee1=new Employee(6,"Shubham",6825);
       employees.add(employee1);

       Employee employee2=new Employee(8,"Madhavi",12345);
       employees.add(employee2);

       Employee employee3=new Employee(2,"Darshan",1234);
       employees.add(employee3);

        System.out.println("sorting by Name");
        employees.sort(new NameComparator());
        Iterator<Employee> a=employees.iterator();
        while (a.hasNext()){
            Employee e=a.next();
            System.out.println(e);
        }
        System.out.println("sorting by Salary");
        employees.sort(new SalaryComparator());
         a=employees.iterator();
        while (a.hasNext()){
            Employee e=a.next();
            System.out.println(e);
        }
        System.out.println("sorting by ID");
        employees.sort(new IdComparator());
        a=employees.iterator();
        while (a.hasNext()){
            Employee e=a.next();
            System.out.println(e);
        }

    }

}
