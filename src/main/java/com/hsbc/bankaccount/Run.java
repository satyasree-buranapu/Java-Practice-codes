package com.hsbc.bankaccount;

public class Run {
    public static void main(String[] args) {

        Bankaccount bankaccount=new SatyaBank();
        bankaccount.deposit(1000);
        bankaccount.withdraw(500);
        bankaccount.checkBalance();

    }
}
