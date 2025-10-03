package com.hsbc.string;

public class Vowel3 {
    public void vowel3(){
        String str="satyasree hello";
        str.length();
        int count=0;
         int count1=0;
        int length=str.length();
        for(int i=0;i<=length-1;i++){
            str.charAt(i);
            char ch=str.charAt(i);
            if(ch=='a' || ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                count=count+1;
            }
            if(ch==' '){
                if(count>count1){
                    count1=count;
                }
                //count1=count;
                count=0;
            }
        }
        System.out.println(count1);
    }
    public static void main(String[] args) {
        Vowel3 vowel3=new Vowel3();
        vowel3.vowel3();
    }
}

