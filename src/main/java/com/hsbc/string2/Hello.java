package com.hsbc.string2;

public class Hello {

    public void hello(String str){

        str.length();
        int length=str.length();
        int count=0;

        for(int i=0;i<=length-1;i=i+1){
            str.charAt(i);
            char ch=str.charAt(i);
            //char ch1=str.charAt(i);
            if(ch==' '){
                count=count+1;
            }
        }
        System.out.println(count+1);
    }

    public static void main(String[] args) {
        Hello hello=new Hello();
        hello.hello("Hello How are you");
    }

}
