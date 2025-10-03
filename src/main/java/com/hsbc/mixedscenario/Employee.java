package com.hsbc.mixedscenario;

public abstract class Employee {
    String name;
    int id;
    public Employee(String name,int id){
        this.name=name;
        this.id=id;

    }
    public abstract int calculateSalary();

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", id=" + id +
                '}';
    }
}
