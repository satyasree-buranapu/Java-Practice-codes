package com.hsbc.vechilemanagementsystem;

public class Truck implements Vechile{
    double loadCapacity;

    public Truck(double loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    @Override
    public void startEngine() {
        System.out.println("Starting truck enginer " + loadCapacity);
    }
}
