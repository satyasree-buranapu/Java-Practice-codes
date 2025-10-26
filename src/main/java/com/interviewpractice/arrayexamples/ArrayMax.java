package com.interviewpractice.arrayexamples;

public class ArrayMax {

    public void arraymax(){
        int[] arr=new int[6];

        arr[0]=6;
        arr[1]=9;
        arr[2]=8;
        arr[3]=1;
        arr[4]=5;
        arr[5]=3;

        int maxnum=0;

        for(int i=0;i<=arr.length-1;i++){
            if(arr[i]>maxnum){
                maxnum=arr[i];
            }
        }
        System.out.println(maxnum);
    }


    public static void main(String[] args) {
        ArrayMax arrayMax=new ArrayMax();
        arrayMax.arraymax();
    }
}
