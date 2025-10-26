package com.hsbc.array;

public class Array {

    public void array(){

        int[] a=new int[10];
        String[] b=new String[10];
        b[0]="SATYA";
        b[1]="SREE";
        for(int i=0;i<b.length;i++){
            System.out.println(b[i]);
        }
        String str="Hello how are you";
        String[] arr=str.split(" ");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
        Array array=new Array();
        array.array();
    }
}
