package com.hsbc.string1;

public class String1 {
    public void string1() {
        String str = "TS08-HH-5398";
//        str.length();
//        int length=str.length();
//        for(int i=0;i<=length-1;i++){
//            str.charAt(i);
//            char ch=str.charAt(i);
        str.replace("HH", "XX");
        String replace = str.replace("HH", "XX");
        System.out.println(replace);
    }

    public static void main(String[] args) {
        String1 string1=new String1();
        string1.string1();
    }
}
