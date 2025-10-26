package com.hsbc.arraymin;

public class ArrayMin {

    public void arraymin(){
        int[] a=new int[5];
        a[0]=10;
        a[1]=8;
        a[2]=9;
        a[3]=2;
        a[4]=6;
        int minarray=Integer.MAX_VALUE;
        for(int i=0;i<a.length-1;i=i+1){
            if(a[i]<minarray){
                minarray=a[i];
            }
        }
        System.out.println(minarray);
    }
    public static void main(String[] args) {
        ArrayMin arrayMin=new ArrayMin();
        arrayMin.arraymin();
    }
}
