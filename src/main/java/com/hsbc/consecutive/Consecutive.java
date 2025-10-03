package com.hsbc.consecutive;

public class Consecutive {
    public void consecutive(String str){
        //String str1="Satya";
        str.length();
        int length=str.length();
        for(int i=0;i<=length-2;i=i+1){
            str.charAt(i);
            char ch=str.charAt(i);
            char ch1=str.charAt(i+1);
           // if(ch=='S'&& ch1=='a'){
                // System.out.println(ch);
//            } else if (ch=='a' && ch1=='t') {
//                System.out.println(ch);
//
//            }else if(ch=='t' && ch1=='y'){
//                System.out.println(ch);
//
//            } else if (ch=='y' && ch1=='a') {
//                System.out.println(ch);
//
//            }else if(ch=='a' && ch1=='s'){
//                System.out.println();
//
//            }else if(ch=='s' && ch1=='r'){
//                System.out.println(ch1);
//
//            } else if (ch=='r' && ch1=='e') {
//                System.out.println(ch1);
               if(ch==ch1){
               // System.out.println();
            }else if(ch!=ch1){
                   System.out.println(ch);
               }

        }

    }

    public static void main(String[] args) {
        Consecutive consecutive=new Consecutive();
        consecutive.consecutive("Satyasree");
    }
}
