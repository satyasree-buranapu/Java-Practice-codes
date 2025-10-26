package com.hsbc.even;

public class Even {
    public void Even(){
        for(int i=1; i<=50; i++){
            if(i%2==0)
                System.out.println(i);
        }
    }

    public static void main(String[] args) {
        Even even=new Even();
        even.Even();
    }
}
