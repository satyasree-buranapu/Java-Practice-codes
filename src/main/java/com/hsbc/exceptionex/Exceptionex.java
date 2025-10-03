package com.hsbc.exceptionex;

public class Exceptionex {
    public void exceptionex(int a,int b) {
        try {
            int result = a / b;
            System.out.println(result);

        }catch (ArithmeticException ex){
            System.out.println("Cannot divide by 0");

        }
    }

    public static void main(String[] args) {
        Exceptionex exceptionex=new Exceptionex();
        exceptionex.exceptionex(5,1);
    }
}

