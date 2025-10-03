package com.hsbc.abstractinheritanceinterface;

public class Run {
    public static void main(String[] args) {

        FullTimeEmployee fullTimeEmployee=new FullTimeEmployee("Satya",25);
        fullTimeEmployee.calculateSalary();
        fullTimeEmployee.calculateTax();

        PartTimeEmployee partTimeEmployee=new PartTimeEmployee("Shubham",10);
        partTimeEmployee.calculateSalary();;
        partTimeEmployee.calculateTax();

        Intern intern=new Intern("Madhavi",5);
        intern.calculateSalary();
        intern.calculateTax();

    }
}
