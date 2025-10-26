package com.hsbc.palindrome;

public class Palindrome {

    public void palindrome() {
        String str = "RADAR";
        StringBuilder str1 = new StringBuilder();

        int length = str.length();
        for (int i = length - 1; i >= 0; i--) {
            str.charAt(i);
            char charAt = str.charAt(i);
            str1.append(charAt);
        }
        String rev = str1.toString();
        System.out.println(rev);
        str.equals(rev);
        if (str.equals(rev)) {
            System.out.println("is a palindrome");
        } else
            System.out.println("not a palindrome");

    }


//    public boolean isPalindrome(String str){
//        int i =0;
//        int j= str.length();
//        while(i<j-1) {
//            if (str.charAt(i) == str.charAt(j - 1)) {
//                i = i + 1;
//                j = j - 1;
//            } else {
//                return false;
//            }
//        }
//        return true;
//    }
//    public void palindrome(){
//        String str="RADAR";
//
//        if(isPalindrome(str)) {
//            System.out.println("It is  palindrom");
//        } else {
//            System.out.println("It is not palindrome");
//        }


    public static void main(String[] args) {
        Palindrome palindrome=new Palindrome();
        palindrome.palindrome();
    }
}
