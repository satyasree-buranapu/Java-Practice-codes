package com.hsbc.abstractthree;

public class Motorcycle extends Vechile {
    boolean hassidecar;

    public Motorcycle(boolean hassidecar){
        this.hassidecar=hassidecar;
        System.out.println("hassidecar");

    }

    @Override
    public void startEngine() {
        System.out.println("Motor cycle engine starting" + hassidecar);
    }

    @Override
    public void stopEngine() {
        System.out.println("Motor cycle engine stopping" + hassidecar);

    }

    @Override
    public void fuelUp() {
        System.out.println("Motocycle is fueling");
    }
}
