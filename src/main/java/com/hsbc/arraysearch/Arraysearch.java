package com.hsbc.arraysearch;

import com.hsbc.array.Array;
import com.hsbc.balloon.Balloon;

public class Arraysearch {
    public void arraysearch(){
        int[] a= new int[6];
        a[0] =0;
        a[1]=1;
        a[2]=2;
        a[3]=3;
        a[4]=4;
        a[5]=5;
        boolean search=false;
        for(int i=0;i<=a.length-1;i++){
            if(a[i]==3){
                search=true;
            }
        }
        if(search){
            System.out.println("Element found");
        }else
            System.out.println("Element not found");

    }

    public static void main(String[] args) {
        Arraysearch arraysearch=new Arraysearch();
        arraysearch.arraysearch();
    }
}
