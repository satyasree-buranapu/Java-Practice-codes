package com.hsbc.librarymix;

public class newNormalization {
    public void normalization(){
        String str="hi my name is satya";
        StringBuilder result=new StringBuilder();

        for(int i=0;i<str.length();i++){
            char first=Character.toUpperCase(str.charAt(i));
            result.append(first);
            if(str.charAt(i)==' '){
               char Next=Character.toUpperCase(str.charAt(i+1));
             result.append(Next);
            }
        }
        System.out.println(result);
    }

    public static void main(String[] args) {
        newNormalization newNormalization=new newNormalization();
        newNormalization.normalization();
    }
}
