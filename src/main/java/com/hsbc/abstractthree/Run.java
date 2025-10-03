package com.hsbc.abstractthree;

public class Run {
    public static void main(String[] args) {


        Vechile vechile=new Car(4);
        vechile.startEngine();
        vechile.stopEngine();
        vechile.fuelUp();

        Vechile vechile1=new Motorcycle(true);
        vechile1.startEngine();
        vechile1.stopEngine();
        vechile1.fuelUp();

    }
}
