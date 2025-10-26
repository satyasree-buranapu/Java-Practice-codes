package com.interviewpractice.arrayexamples;

public class ArrayMin {

    public void arraymin(){
        int[] arr=new int[6];

        arr[0]=2;
        arr[1]=4;
        arr[2]=8;
        arr[3]=6;
        arr[4]=9;

        int minnum=Integer.MAX_VALUE;

        for(int i=0;i<arr.length-1;i++){
            if(arr[i]<minnum){
               minnum=arr[i];
            }
        }
        System.out.println(minnum);
    }

    public static void main(String[] args) {
        ArrayMin arrayMin=new ArrayMin();
        arrayMin.arraymin();
    }

}
