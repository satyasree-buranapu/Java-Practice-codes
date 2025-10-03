package com.hsbc.abstractone;

public class Child1 extends Abstractone {
    public void child1(){
        System.out.println("Child1");
    }

    @Override
    public void abstractone() {
        System.out.println("Child1");
    }
}
