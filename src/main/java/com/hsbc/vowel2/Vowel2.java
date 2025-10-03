package com.hsbc.vowel2;

public class Vowel2 {
    public void vowel2(){
        String str="SHUBHAM";
        str.length();
        int count=0;
        int length=str.length();
        for(int i=0;i<=length-1;i++){
            str.charAt(i);
            char ch=str.charAt(i);
            if(ch!='A' && ch!='E'&& ch!='I'&& ch!='O' && ch!='U'){
                count=count+1;
            }
        }
        System.out.println(count);

      }
    public static void main(String[] args) {
         Vowel2 vowel2=new Vowel2();
         vowel2.vowel2();
    }
}
