package com.hsbc.abstractinheritanceinterface;

public class PartTimeEmployee extends Employee implements Taxable{
    public PartTimeEmployee(String name, int id) {
        super(name, id);
    }

    @Override
    public void calculateSalary() {
        System.out.println("Name" + name + "id" +id + "calculatesalary=20");

    }

    @Override
    public void calculateTax() {
        System.out.println("Name" + name + "id" +id + "calculateTax=2");

    }
}
