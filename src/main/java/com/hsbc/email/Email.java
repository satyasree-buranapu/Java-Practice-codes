package com.hsbc.email;

public class Email {

    public void email(){

        String email="satyasree.buranapu@gmail.com";

        int beginindex=email.indexOf("@");
        int endindex=email.indexOf(".com");
        email.substring(beginindex+1,endindex);
        String substring=email.substring(beginindex+1,endindex);
        System.out.println(substring);
    }

    public static void main(String[] args) {
        Email email=new Email();
        email.email();
    }
}
