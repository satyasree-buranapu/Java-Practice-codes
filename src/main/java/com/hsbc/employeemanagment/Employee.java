package com.hsbc.employeemanagment;

public abstract class Employee {
    int id;
    String name;
    String department;

    public Employee(int id,String name,String department){
        this.id=id;
        this.name=name;
        this.department=department;

    }
    public abstract String getDetails();
}
