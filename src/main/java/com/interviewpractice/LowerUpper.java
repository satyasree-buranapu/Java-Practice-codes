package com.interviewpractice;

public class LowerUpper {

    public void LowerUpper() {
        String str="Satya";
        String str1="sree";

        str.toLowerCase();
        String lowercase=str.toLowerCase();
        System.out.println(lowercase);

        str1.toUpperCase();
        String Uppercase=str1.toUpperCase();
        System.out.println(Uppercase);

    }

    public static void main(String[] args) {
        LowerUpper lowerUpper=new LowerUpper();
        lowerUpper.LowerUpper();
    }
}
