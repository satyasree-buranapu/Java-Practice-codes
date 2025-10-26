package com.hsbc.destination;

public class Destination {
    public void destination(){
        float distance=100;
        int speed=50;
        float time=distance/speed;
       // System.out.println("destination"+time +"hours");
        System.out.println("destination"+"="+time+"hours");
    }

    public static void main(String[] args) {
        Destination destination=new Destination();
        destination.destination();
    }
}
