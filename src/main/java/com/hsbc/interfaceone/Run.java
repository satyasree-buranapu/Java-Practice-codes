package com.hsbc.interfaceone;

public class Run {
    public static void main(String[] args) {
        Car car = new Honda();
        car.engine();

        Car car1 = new Valvo();
        car1.engine();
    }
}
