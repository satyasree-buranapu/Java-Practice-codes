package com.interviewpractice;

//Not an Vowel Count of a String

public class VowelCount1 {

    public void VowelCount(){
        String str="BURANAPU";
        int length=str.length();
        int count=0;

        for(int i=0;i<=length-1;i++){
            str.charAt(i);
            char ch=str.charAt(i);
            if(ch!='A' && ch!='E' && ch!='I' && ch!='O' && ch!='U'){
                count=count+1;
            }
        }
        System.out.println(count);
    }

    public static void main(String[] args) {
        VowelCount1 vowelCount1=new VowelCount1();
        vowelCount1.VowelCount();
    }
}
