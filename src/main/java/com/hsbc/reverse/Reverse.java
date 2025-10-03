package com.hsbc.reverse;

public class Reverse {
    public void reverse(){
        String str="Satya";
        //str.length();
        int length=str.length();
        StringBuilder str1=new StringBuilder();

        for(int i=length-1;i>=0;i--){
           // str1.append(i);
            str.charAt(i);
            char chartAt=str.charAt(i);
            str1.append(chartAt);
        }
        System.out.println(str1);
    }

    public static void main(String[] args) {
        Reverse reverse=new Reverse();
        reverse.reverse();
    }
}
