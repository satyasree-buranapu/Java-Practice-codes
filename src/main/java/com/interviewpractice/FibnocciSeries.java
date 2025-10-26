package com.interviewpractice;

public class FibnocciSeries {

    public void FibnocciSeries() {
        int number1 = 0;
        int number2 = 1;
        System.out.print(number1 + " " + number2 + " ");
        for (int i = 2; i <= 10; i++) {
            int number3 = number1 + number2;
            System.out.print(number3 + " ");
            number1 = number2;
            number2 = number3;
        }
    }
    public static void main(String[] args) {
        FibnocciSeries fibnocciSeries=new FibnocciSeries();
        fibnocciSeries.FibnocciSeries();
    }
}
