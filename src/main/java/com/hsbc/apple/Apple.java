package com.hsbc.apple;

public class Apple {
    public void apple(){

        String str="APPLE";
        str.length();
        int length=str.length();
        for(int i=0;i<length;i++){
            char ch=str.charAt(i);
            if(ch=='A') {
                System.out.println('Z');
            }else if(ch=='P') {
                System.out.println('Y');
            }else if(ch=='P') {
                System.out.println('Y');
            }else if(ch=='L') {
                System.out.println('X');
            }else if(ch=='E')
            System.out.println('W');
            }
        }

    public static void main(String[] args) {
        Apple apple=new Apple();
        apple.apple();
    }

    }



