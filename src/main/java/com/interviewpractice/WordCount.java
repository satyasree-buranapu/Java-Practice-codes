package com.interviewpractice;

public class WordCount {

    public void wordcount(String str){
        str.length();
        int length=str.length();
        int count=0;

        for(int i=0;i<=length-1;i++){
            str.charAt(i);
            char ch=str.charAt(i);
            if(ch==' '){
                count=count+1;
            }
        }
        System.out.println(count+1);
    }

    public static void main(String[] args) {
        WordCount wordCount=new WordCount();
        wordCount.wordcount("Hello Hi How Are");
    }
}
