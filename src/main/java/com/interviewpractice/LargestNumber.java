package com.interviewpractice;

public class LargestNumber {

        public int largestnumber(int num1,int num2) {

        if(num1>num2){
            return num1;
        }else{
            return num2;
        }
    }

    public static void main(String[] args) {
        LargestNumber largestNumber=new LargestNumber();
        System.out.println("Largest Number is " +largestNumber.largestnumber(50,30));
    }
}
