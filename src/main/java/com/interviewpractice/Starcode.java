package com.interviewpractice;

public class Starcode {

    public void Starcode(){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
        public static void main (String[]args){
            Starcode starcode = new Starcode();
            starcode.Starcode();
        }

    }
