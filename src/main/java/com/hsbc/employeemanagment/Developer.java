package com.hsbc.employeemanagment;

public class Developer extends Employee{
    public Developer(int id, String name, String department) {
        super(id, name, department);
    }

    @Override
    public String getDetails() {
        return "id"+ id+ "name" + name + "department" + department;
    }
}
