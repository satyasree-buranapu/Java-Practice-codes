package com.hsbc.firstandlast;

public class Firstandlast {
    public void firstandlast(){
        int arr [] = new int[] {10,20,30,4};
        int first= arr[0];
        int last= arr[arr.length-1];
        int swap=first;
        arr[0]=last;
        arr[arr.length-1]=swap;

        for(int i=0;i<=arr.length-1;i++){
            System.out.println(arr[i]);

        }
    }

    public static void main(String[] args) {
        Firstandlast firstandlast=new Firstandlast();
        firstandlast.firstandlast();
    }
}
