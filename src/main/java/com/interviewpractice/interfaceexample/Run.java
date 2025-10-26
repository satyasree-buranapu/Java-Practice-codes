package com.interviewpractice.interfaceexample;

public class Run {
    public static void main(String[] args) {
        HSBCBank hsbcBank=new HSBCBank();
        hsbcBank.deposit(1000);
        hsbcBank.withdraw(500);
        hsbcBank.checkBalance();
    }
}
