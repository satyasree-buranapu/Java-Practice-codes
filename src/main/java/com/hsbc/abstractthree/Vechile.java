package com.hsbc.abstractthree;

public abstract class Vechile {

    public abstract void startEngine();
    public abstract void stopEngine();

    public void fuelUp(){
        System.out.println("Fueling up the vehicle...");
    }

}

