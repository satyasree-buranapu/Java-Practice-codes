package com.hsbc.satya1;

public class Satya {
    public void satya(){
        String str =  "STARE";
        String str1 = "AYSE";
        StringBuilder str2= new StringBuilder();
        str.length();
        int length=str.length();
        for(int i=0;i<str.length();i=i+1){
            str.charAt(i);
            char ch=str.charAt(i);
            str2.append(ch);
           if(i>=str1.length()){
           } else{
               str2.append(str1.charAt(i));
           }

        }
        System.out.println(str2);
    }

    public static void main(String[] args) {
        Satya satya=new Satya();
        satya.satya();
    }
}
