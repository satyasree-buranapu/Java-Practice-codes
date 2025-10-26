package com.hsbc.large;

public class Large {

    public int largest(int num1,int num2){
        if(num1>num2)
            return num1;
        else {
            return num2;
        }
    }

    public static void main(String[] args) {
        Large large =  new Large();
        System.out.println("the largest num is " +large.largest(10,20));
    }
}
