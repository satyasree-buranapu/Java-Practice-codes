package com.hsbc.abstractinheritanceinterface;

public class Intern extends Employee implements Taxable{
    public Intern(String name, int id) {
        super(name, id);
    }

    @Override
    public void calculateSalary() {
        System.out.println("Name" + name +"id" + id +"calculatesalary=10");

    }

    @Override
    public void calculateTax() {
        System.out.println("Name" + name +"id" + id +"calculateTax=2");

    }
}
