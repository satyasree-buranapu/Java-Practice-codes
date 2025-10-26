package com.hsbc.satya;

public class Satya {
    public void satya() {
        String str = "Hi My Name is Satya";
        str.length();
        int length = str.length();
        int store=1;
         int count=0;
        for (int i=0;i<=length-1;i++) {
            System.out.println(i);
            char ch=str.charAt(i);
            if(ch=='S'){
                count=count+1;
                System.out.println(length + "+length+ count "+count);

        }
            }

        }

    public static void main(String[] args) {
        Satya satya=new Satya();
        satya.satya();
    }

    }

