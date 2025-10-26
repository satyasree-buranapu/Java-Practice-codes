package com.interviewpractice;

public class Exceptionex {

    public void exception(int a,int b){
        try{
            int result=a/b;
            System.out.println(result);
        }catch (ArithmeticException ex){
            System.out.println("Cannot divide");
        }
    }

public static void main(String[] args) {
        Exceptionex exceptionex=new Exceptionex();
        exceptionex.exception(50,0);
    }
}

