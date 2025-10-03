package com.hsbc.starcode;

public class Starcode {
    public void starcode(){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Starcode starcode=new Starcode();
        starcode.starcode();
    }
}
