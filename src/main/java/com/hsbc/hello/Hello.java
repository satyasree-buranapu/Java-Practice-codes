package com.hsbc.hello;

public class Hello {
    public void hello(){
        String str = "hi my name is satyasree";
        String search = "satya";

        int searchlength=4;
        int searchindex=0;

        str.length();
        int length=str.length();
        for(int i=0;i<=length-1;i=i+1) {
            str.charAt(i);
            char ch = str.charAt(i);
            if(ch==ch){
                i++;
                if(searchindex==searchlength){
                }
                System.out.println("Match found");
                return;
            }else {
                searchindex=0;
            }
            System.out.println("Match not found");
        }
        }

    public static void main(String[] args) {
        Hello hello=new Hello();
        hello.hello();
    }
}
