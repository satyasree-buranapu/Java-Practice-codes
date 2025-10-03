package com.hsbc.abstractthree;

public class Car extends Vechile {
    int doors;
    public Car(int doors){
        this.doors=doors;
        System.out.println("Number of doors");

    }

    @Override
    public void startEngine() {
        System.out.println("Starting car engine" + " Number of doors" + doors );

    }

    @Override
    public void stopEngine() {
        System.out.println("Stop car engine" + "Number of doors" + doors);

    }
}
