package com.interviewpractice;

import javax.print.DocFlavor;

public class StringReverse {

    public void StringReverse() {

       String str="Srinivas";
       int length=str.length();
       StringBuilder str1=new StringBuilder();

       for(int i=length-1;i>=0;i--){
           str.charAt(i);
           char ch=str.charAt(i);
           str1.append(ch);
       }
        System.out.println(str1);

    }


    public static void main(String[] args) {
        StringReverse stringReverse=new StringReverse();
        stringReverse.StringReverse();
    }

}

