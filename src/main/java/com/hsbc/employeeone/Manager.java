package com.hsbc.employeeone;

public class Manager extends Employee{
    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("Manager " + "Name" + name + "salary" +salary);
    }
    public Manager(String name, double salary) {
        super(name, salary);

    }
}
