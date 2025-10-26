package com.interviewpractice;

public class Consecutive {

   public void consecutive(String str) {

       str.length();
       int length = str.length();

       for (int i = 0; i <= length - 2; i++) {
           str.charAt(i);
           char ch = str.charAt(i);
           char ch1 = str.charAt(i + 1);

           if (ch != ch1) {
               System.out.print(ch);
           }
       }
   }

    public static void main(String[] args) {
        Consecutive consecutive=new Consecutive();
        consecutive.consecutive("Satyasree");
    }
}
