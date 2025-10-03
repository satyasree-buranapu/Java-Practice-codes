package com.hsbc.employeeone;

public class Employee {
    public Employee(String name,double salary) {
        this.name=name;
        this.salary=salary;
    }
    String name;
    double salary;
    public void showDetails(){
        System.out.println("Employee " + "Name " + name + "Salary" + salary);
    }
}