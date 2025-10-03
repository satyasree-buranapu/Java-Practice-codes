package com.hsbc.mixedscenario;

public class Intern extends Employee{
    int stipend;

    public Intern(String name, int id) {
        super(name, id);
        this.stipend=10;
    }

    @Override
    public int calculateSalary() {
        return stipend;
    }
}
