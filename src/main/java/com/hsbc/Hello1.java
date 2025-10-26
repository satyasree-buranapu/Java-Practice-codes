package com.hsbc;

public class Hello1 {
    public void hello1(){

        String str = "Hi my name is satyasree";
        String search = "satya";

        int searchlength=search.length();
        int searchIndex=0;
        for(int i=0;i<str.length()-1;i=i+1){
            char ch=str.charAt(i);
            char searchch=search.charAt(searchIndex);
            if(ch==searchch){
                searchIndex++;
            }else{
                searchIndex=0;
            }
            if(searchIndex==searchlength){
                System.out.println("Match found");
                return;
            }

        }
    }

    public static void main(String[] args) {
        Hello1 hello1=new Hello1();
        hello1.hello1();

    }
}
