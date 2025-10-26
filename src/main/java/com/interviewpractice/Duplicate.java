package com.interviewpractice;

public class Duplicate {

    public void duplicate() {
        String str = "SATYA";
        int length = str.length();

        for (int i = 1; i <= length - 1; i++) {
            int CurrentIndex = i;
            int PreviousIndex = i - 1;
            char ch = str.charAt(CurrentIndex);
            char ch1 = str.charAt(PreviousIndex);
            if (ch == ch1) {
                System.out.println("Duplicate");
            } else {
                System.out.println("Not Duplicate");
            }
        }
    }
    public static void main(String[] args) {
        Duplicate duplicate=new Duplicate();
        duplicate.duplicate();
    }
}
