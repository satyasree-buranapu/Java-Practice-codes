package com.hsbc.Calculator1;

public class SimpleCalculator implements Calculator1 {

    @Override
    public void add(int a, int b) {
        int sum=a+b;
        System.out.println(sum);
    }
}
