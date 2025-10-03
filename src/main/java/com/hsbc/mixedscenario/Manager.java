package com.hsbc.mixedscenario;

public class Manager extends Employee{
    int fixedsalary;

    public Manager(String name, int id) {
        super(name, id);
        this.fixedsalary=100;
    }
    @Override
    public int calculateSalary() {
        return this.fixedsalary;

    }
}
