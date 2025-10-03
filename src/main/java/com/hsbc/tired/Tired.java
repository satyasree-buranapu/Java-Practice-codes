package com.hsbc.tired;

public class Tired {
    public  void tired(){
        String[] a=new String[6];
        a[0]="100";
        a[1]="200";
        a[2]="300";
        a[3]="400";
        a[4]="500";
        a[5]="600";
        int satyaWin=0;
        int shubhamWin=0;
        for(int i=0;i<a.length-1;i=i+2){
            int satya=Integer.parseInt(a[i]);
            int shubham=Integer.parseInt(a[i+1]);
            if(satya>shubham){
                satyaWin=satyaWin+1;
            }else {
                shubhamWin = shubhamWin + 1;
            }

            }
            if(satyaWin>shubhamWin){
                System.out.println("Satya is happy");
            }else
                System.out.println("Shubham is happy");
        }

    public static void main(String[] args) {
        Tired tired=new Tired();
        tired.tired();
    }
}
