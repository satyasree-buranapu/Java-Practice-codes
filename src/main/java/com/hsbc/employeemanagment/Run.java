package com.hsbc.employeemanagment;

import java.util.Iterator;
import java.util.List;

public class Run {
    public static void main(String[] args) {
        Employee employee=new Developer(120,"satya","CSE");
        Maplist maplist=new Maplist();
        maplist.adddepatmentname("CSE",employee);

        Employee employee1=new Developer(121,"Madhavi","ECE");
       // Maplist maplist1=new Maplist();
        maplist.adddepatmentname("ECE",employee1);

        List<Employee> b=maplist.List_of_employees("CSE");
        Iterator<Employee> c=b.iterator();
        while(c.hasNext()){
            Employee d=c.next();
            System.out.println(d.getDetails());
        }
    }

}
