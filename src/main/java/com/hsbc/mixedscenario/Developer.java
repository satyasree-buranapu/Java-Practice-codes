package com.hsbc.mixedscenario;

public class Developer extends Employee{
    int hour;
    int rate;

    public Developer(String name, int id) {
        super(name, id);
        this.hour=hour;
        this.rate=rate;
    }

    @Override
    public int calculateSalary() {
        return this.hour*this.rate;
    }
}
