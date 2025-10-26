package com.hsbc.age;

public class Person {

    public Person(String name,int age){
        this.name=name;
        this.age=age;
    }

    String name;
    int age;
    void showDetails(){
        System.out.println("Name" + name + "age" + age);
    }

}
