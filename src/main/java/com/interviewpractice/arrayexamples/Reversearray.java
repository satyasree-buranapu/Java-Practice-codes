package com.interviewpractice.arrayexamples;

public class Reversearray {

    public void reversearray(){
        int arr[]=new int[] {4,8,5,0};
        for(int i=arr.length-1;i>=0;i--){
            System.out.print(" "+arr[i]);
        }
    }


    public static void main(String[] args) {
        Reversearray reversearray=new Reversearray();
        reversearray.reversearray();
    }
}
