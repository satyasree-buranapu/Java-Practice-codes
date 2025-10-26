package com.interviewpractice;

public class Palindrome {

    public void Palindrome() {
        String str = "MADAM";
        int length = str.length();
        StringBuilder str1 = new StringBuilder();

        for (int i = length - 1; i >= 0; i--) {
            str.charAt(i);
            char ch = str.charAt(i);
            str1.append(ch);
        }
        String rev = str1.toString();
        System.out.println(rev);
        str.equals(rev);
        if (str.equals(rev)) {
            System.out.println("Polindrome");
        } else {
            System.out.println("Not Polindrome");
        }
    }

    public static void main(String[] args) {
        Palindrome palindrome=new Palindrome();
        palindrome.Palindrome();
    }
}
