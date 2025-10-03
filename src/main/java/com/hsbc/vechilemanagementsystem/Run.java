package com.hsbc.vechilemanagementsystem;

import java.util.Scanner;

public class Run {

    public static void main(String[] args) {
        int n=1;
        Scanner scanner = new Scanner(System.in);
        while (true){
            n =scanner.nextInt();
            Vechile vechile ;
            if(n==1){
                vechile = new Truck(3);
            } else {
                vechile = new Car(23);
            }
            vechile.startEngine();
        }


    }
}
