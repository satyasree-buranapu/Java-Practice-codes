package com.hsbc.space;

public class Space {
    public void space(){
        String str="   My name is Satyasree";
        str.length();
        int travel=0;
        int length=str.length();
        for(int i=length-1;i>=0;i--){
            travel=travel+1;

            char ch=str.charAt(i);
            //System.out.println(ch);
            if(ch==' '){
                System.out.println(travel-1);
                return;
            }



        }


    }
}
