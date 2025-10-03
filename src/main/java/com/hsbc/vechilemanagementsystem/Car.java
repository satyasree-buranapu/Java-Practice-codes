package com.hsbc.vechilemanagementsystem;

public class Car implements Vechile{
    int numberOfDoors;

    public Car(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;

    }

    @Override
    public void startEngine() {
        System.out.println("Car engine is starting with no of door "+ this.numberOfDoors);
    }

}
