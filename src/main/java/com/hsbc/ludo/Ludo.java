package com.hsbc.ludo;

public class Ludo {

    public void ludo(String str){
        int A=0;
        int B=0;
        int C=0;
        int D=0;

        str.length();
        int length=str.length();
        for(int i=0;i<str.length()-1;i=i+1){
            char ch=str.charAt(i);
            if(ch=='A') {
                A = A + 1;
            } else if (ch=='B') {
                B=B+1;

            } else if (ch=='C') {
                C=C+1;

            } else if (ch=='D') {
                D=D+1;
            }

            }
        if(A>B && A>C && A>D){
            System.out.println("A is the winner");

        } else if (B>A && B>C && B>D) {
            System.out.println("B is the winner");

        } else if (C>A && C>B && C>D) {
            System.out.println("C is the winner");

        } else if (D>A && D>B && D>C) {
            System.out.println("D is the winner");

        }
    }

    public static void main(String[] args) {
        Ludo ludo=new Ludo();
        ludo.ludo("AABBCCCD" );
    }
}
