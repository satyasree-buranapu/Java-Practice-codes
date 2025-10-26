package com.interviewpractice;


public class OddNumbers {
    public void OddNumbers(){
        int num=5;
            if(num%2==0){
                System.out.println("Even");
            }else{
                System.out.println("Odd");
            }
        }

    public static void main(String[] args) {
        OddNumbers oddNumbers=new OddNumbers();
        oddNumbers.OddNumbers();
    }
}
