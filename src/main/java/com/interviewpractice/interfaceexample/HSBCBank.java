package com.interviewpractice.interfaceexample;

public class HSBCBank implements Bankaccount{
    public double amount=2000;

    @Override
    public void deposit(double amt) {
        amount=amount+amt;
    }

    @Override
    public void withdraw(double amt) {
        amount=amount-amt;

    }

    @Override
    public void checkBalance() {
        System.out.println(amount);

    }
}
