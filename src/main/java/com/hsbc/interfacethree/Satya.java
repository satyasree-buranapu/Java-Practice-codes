package com.hsbc.interfacethree;

public class Satya implements Flayable, Swimmable{
    @Override
    public void fly() {
        System.out.println("Satya is flying");
    }

    @Override
    public void swim() {
        System.out.println("Satya is swimming");

    }

}
