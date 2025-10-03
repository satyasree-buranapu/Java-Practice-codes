package com.hsbc.employeemanagment;

public class Manager extends Employee{
    public Manager(int id, String name, String department) {
        super(id, name, department);
    }

    @Override
    public String getDetails() {
        return "id"+ id+ "name" + name + "department" + department;
    }
}
