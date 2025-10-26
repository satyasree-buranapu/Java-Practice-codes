package com.hsbc.start;

public class Start {
    public void start(){
        String str="SATYA";
        boolean startsWith=str.startsWith("S");
        boolean endsWith=str.endsWith("A");
        if(startsWith && endsWith){
            System.out.println(true);
        }
        else {
            System.out.println(false);
        }
    }

    public static void main(String[] args) {
        Start start=new Start();
        start.start();
    }
}
