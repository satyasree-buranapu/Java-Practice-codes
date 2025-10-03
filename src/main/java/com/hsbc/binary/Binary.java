package com.hsbc.binary;

public class Binary {
    public void binary(String str1) {
        str1.length();
        int length = str1.length();
        for (int i = 0; i <= length - 2; i=i+2) {
            str1.charAt(i);
           char ch = str1.charAt(i);
           char ch1=str1.charAt(i+1);
            if (ch=='0' && ch1=='0') {
                System.out.println("A");
            } else if (ch=='0' && ch1=='1') {
                System.out.println("T");
            } else if (ch=='1' && ch1=='0') {
                System.out.println("C");
            } else if (ch=='1' && ch1=='1') {
                System.out.println("G");
            }
        }

    }

    public static void main(String[] args) {
        Binary binary=new Binary();
        binary.binary("111000");
    }
}
