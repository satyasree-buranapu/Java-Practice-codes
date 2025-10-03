package com.hsbc.smallnumberarray;

public class StrSmallest extends Smallest {

    public StrSmallest(String str) {
        super(convert(str));
    }
    public static int[] convert(String str){
        String[] arr=str.split(",");
        int[] arr1=new int[arr.length];
        for(int i=0;i<=arr.length-1;i++){
            arr1[i]=Integer.parseInt(arr[i]);
        }
        return arr1;

    }
    public void strsmallest(){
        String a;
        System.out.println("a");
    }
}
