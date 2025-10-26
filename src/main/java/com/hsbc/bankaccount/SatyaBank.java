package com.hsbc.bankaccount;

public class SatyaBank implements Bankaccount{

    public double amount=1000;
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
