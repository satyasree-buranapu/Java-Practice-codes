package com.hsbc.calculator;

public class Calculator {
    public int calculate(String type, int num1,int num2) {
        if (type.equals("sum")) {
            return sum(num1, num2);
        } else if (type.equals("mul")) {
            return mul(num1, num2);
        } else if (type.equals("min")) {
            return min(num1, num2);

        }
        return 0;
    }

    int a=10;
    private int sum(int num1,int num2){
        int sum=num1+num2;
                return sum;
    }
   private int mul(int num1,int num2){
        int mul=num1*num2;
           return mul;

    }
    private int min(int num1, int num2){
        int min=num1-num2;
        return min;

    }

}
