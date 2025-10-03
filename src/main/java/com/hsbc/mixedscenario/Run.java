package com.hsbc.mixedscenario;

public class Run {
    public static void main(String[] args) throws Exception {
        Employee employee=new Developer("Shubham",20);
        Employee employee1=new Manager("Satya",10);
        Employee employee2=new Intern("Madhavi",30);

        Employeemanagement employeemanagement=new Employeemanagement();
        employeemanagement.addemployee(employee,20);
        employeemanagement.addemployee(employee1,10);
        employeemanagement.addemployee(employee2,30);


        employeemanagement.getEmployee(20);
        Employee e=employeemanagement.getEmployee(20);
        System.out.println(e);

    }
}
