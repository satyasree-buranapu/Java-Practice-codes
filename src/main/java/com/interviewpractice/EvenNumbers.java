package com.interviewpractice;

public class EvenNumbers {
    public void EvenNumbers() {
        for (int i = 0; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {
        EvenNumbers evenNumbers=new EvenNumbers();
        evenNumbers.EvenNumbers();
    }

}
