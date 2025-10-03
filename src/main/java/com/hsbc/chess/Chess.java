package com.hsbc.chess;

public class Chess {
    public void chess(String str){
        str.length();
        int length=str.length();
        int X=0;
        int O=0;
        for(int i=0;i<str.length();i=i+1){
            char ch=str.charAt(i);
            if(ch=='X'){
                X=X+1;
            }else if(ch=='O'){
                O=O+1;
            }
        }
        if(X>O){
            System.out.println("X is the winner");
        } else if (O>X) {
            System.out.println("O is the winner");
        }
    }
 public static void main(String[] args) {
        Chess chess=new Chess();
        chess.chess("XOOOOXX");
    }
}
