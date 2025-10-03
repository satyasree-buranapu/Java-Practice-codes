package com.hsbc.market;

public class Market {
    public void market(){
        String[] a=new String[4];
        a[0]="plum=40";
        a[1]="patato=10";
        a[2]="carrot=60";
        a[3]="beatroot=30";
        int totalCost=0;

        for(int i=0;i<=a.length-1;i++){
            char cost=a[i].charAt(i);
            String element=a[i];
            String elementPrice[] = element.split("=");
            System.out.println(element);
           int price=Integer.parseInt(elementPrice[1]);
            totalCost=totalCost+price;

            }
        System.out.println(totalCost);
        }

public static void main(String[] args) {
    Market market=new Market();
    market.market();
}
}
