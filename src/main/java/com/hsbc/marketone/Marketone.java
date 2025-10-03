package com.hsbc.marketone;

public class Marketone {
    public void marketone(){
        String[] a=new String[4];
        a[0]="plum=140";
        a[1]="patato=10";
        a[2]="carrot=60";
        a[3]="beatroot=30";

        int maxCost=0;
        int totalCost=0;
        String elementname=" ";

        for(int i=0;i<a.length-1;i++){
            String element=a[i];
            String elementPrice[] = element.split("=");
            int Price=Integer.parseInt(elementPrice[1]);
            if(maxCost<Price){
                maxCost=Price;
                elementname=elementPrice[0];
            }

        }
        System.out.println(elementname);
    }

    public static void main(String[] args) {
        Marketone marketone=new Marketone();
        marketone.marketone();
    }
}
