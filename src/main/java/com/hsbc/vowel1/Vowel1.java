package com.hsbc.vowel1;

public class Vowel1 {
    public void vowel1(){
        String str="SHUBHAM";
        str.length();
        int count=0;
        int length=str.length();
        for(int i=0;i<=length-1;i++){
            str.charAt(i);
            char ch=str.charAt(i);
            if(ch=='A' ||ch=='E' ||ch=='I'|| ch=='O'||ch=='U'){
                count=count+1;
            }
        }
        System.out.println(count);
    }

    public static void main(String[] args) {
        Vowel1 vowel1=new Vowel1();
        vowel1.vowel1();
    }
}
