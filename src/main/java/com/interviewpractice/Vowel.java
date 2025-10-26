package com.interviewpractice;

//To check whether the String is vowel or not

public class Vowel {

    public void Vowel() {
        String str = "SRINIVAS";
        int length = str.length();

        for (int i = 0; i <= length - 1; i++) {
            str.charAt(i);
            char ch = str.charAt(i);
            System.out.println(ch);
            if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                System.out.println("Vowel");
            } else {
                System.out.println("Not Vowel");
            }
        }
    }
    public static void main(String[] args) {
        Vowel vowel=new Vowel();
        vowel.Vowel();
    }
}
