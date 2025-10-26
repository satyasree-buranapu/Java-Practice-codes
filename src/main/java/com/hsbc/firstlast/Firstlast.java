package com.hsbc.firstlast;

public class Firstlast {

    public void execute(){
        String str = "Satyasree";
        for(int i = 1; i< str.length()-1; ++i){
            char ch = str.charAt(i);
            System.out.println("[ch = "+ch + ", i ="+i+"]");
        }
    }

    public static void main(String[] args) {
        Firstlast firstlast=new Firstlast();
        firstlast.execute();


    }
}
