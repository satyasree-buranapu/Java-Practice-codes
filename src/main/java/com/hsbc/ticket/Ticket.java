package com.hsbc.ticket;

public class Ticket {
    public void ticket(){
        float distance=10;
        int fare=5;
        float totalfare=distance*fare;
        System.out.println("Total fare" + "="+totalfare);
        //Total fare of the distance of 5 Km is 50 Rs
        String s8="Satya";
        int length = s8.length();

        // Length of 'HI' is > 3
        System.out.println("Length of '"+ s8 + "' is > " +length);
        System.out.println("Total fare of the distance for " +distance +" KM is " +totalfare +" RS");
    }
}
