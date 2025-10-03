package com.hsbc.age;

public class Student extends Person {


    @Override
    void showDetails() {
        super.showDetails();
        System.out.println("Roll_number" + roll_number + " college_name" + college_name);
    }
    int roll_number;
    String college_name;

    public Student(String name, int age, int roll_number,String college_name) {
        super(name, age);
        this.roll_number=roll_number;
        this.college_name=college_name;

    }
}
