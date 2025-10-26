package com.hsbc.reversearray;

public class Reversearray {

    public void reversearray(){
        int arr[] = new int [] {3,2,6,1,8};

        for(int i= arr.length-1;i>=0;i--){
            System.out.print(" " + arr[i]);
        }
    }

    public static void main(String[] args) {
        Reversearray reversearray=new Reversearray();
        reversearray.reversearray();
    }
}
