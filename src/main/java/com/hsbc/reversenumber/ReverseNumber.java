package com.hsbc.reversenumber;

public class ReverseNumber {
    public void reversenumber(int no){
        while (no>0){
            System.out.print(no%10);
            no=no/10;
        }

    }

    public static void main(String[] args) {
        ReverseNumber reverseNumber=new ReverseNumber();
        reverseNumber.reversenumber(763);
    }
}
