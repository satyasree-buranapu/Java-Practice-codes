package com.hsbc.manager;

public class Manager {
    public void manager(){
        String str="shubham khandelwal";
        str.length();
        int length=str.length();
        for(int i=0;i<str.length();i++){
            str.charAt(i);
            char ch=str.charAt(i);
            if(i%4==0){
                System.out.println(str.charAt(i));
            }
        }

    }

    public static void main(String[] args) {
        Manager manager=new Manager();
        manager.manager();
    }
}
