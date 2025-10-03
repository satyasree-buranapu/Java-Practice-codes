package com.hsbc.arrayjoker;

import org.example.Main;

public class Joker {
    public void joker(){
        String [] jokerArray = new String[]{"jokerA ", "joberB ", "jokerC "};
        int [] round = new int[] {10,20,30};
        for(int i=0;i< jokerArray.length;i=i+1) {
            System.out.println(jokerArray[i] + round[i]);
        }

    }

    public static void main(String[] args) {
        Joker joker=new Joker();
        joker.joker();
    }
}
