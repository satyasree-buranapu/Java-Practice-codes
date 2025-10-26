package com.hsbc.arraymax;

public class ArrayMax {

    public void arraymax(){
        int[] a=new int[6];
        a[0]=7;
        a[1]=1;
        a[2]=2;
        a[3]=3;
        a[4]=4;
        a[5]=5;
        int maxnum=0;
        for(int i=0;i<=a.length-1;i++){
            if(a[i]>maxnum){
                maxnum=a[i];
            }
        }
            System.out.println(maxnum);
        }
    public static void main(String[] args) {
        ArrayMax arrayMax=new ArrayMax();
        arrayMax.arraymax();
    }
}
