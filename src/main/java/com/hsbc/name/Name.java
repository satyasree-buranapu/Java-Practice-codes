package com.hsbc.name;


public class Name {
    public void name(){
        String str="SATYA";

       char charAt=str.charAt(0);
        int length=str.length();
        char charAT=str.charAt(length-1);
       // String str1=String str=+CharAT+"";
        String str1 = String.valueOf(charAt)+ String.valueOf(charAT);
        System.out.println(str1);

    }

    public static void main(String[] args) {
        Name name=new Name();
        name.name();
    }
}
