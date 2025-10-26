package com.interviewpractice;

//Vowel count in a String
public class VowelCount {

    public void VowelCount(){
        String str="SREE";
        int length=str.length();
        int count=0;

        for(int i=0;i<=length-1;i++){
            str.charAt(i);
            char ch=str.charAt(i);
            if(ch=='A'|| ch=='E' || ch=='I'||ch=='O'||ch=='U'){
                count=count+1;
            }
        }
        System.out.println(count);
    }

    public static void main(String[] args) {
        VowelCount vowelCount=new VowelCount();
        vowelCount.VowelCount();
    }
}
