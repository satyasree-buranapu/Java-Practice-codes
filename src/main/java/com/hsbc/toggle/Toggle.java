package com.hsbc.toggle;

public class Toggle {
    public void toggle(){
        String str="satyasree";
        str.length();
        int length=str.length();
        for(int i=0;i<=length-1;i++){
            if(i % 2==0) {
                char ch = str.charAt(i);
                String.valueOf(ch);
                String str1=String.valueOf(ch);
                str1.toLowerCase();
                System.out.print(str1.toLowerCase());
            }else{
                char ch=str.charAt(i);
                String.valueOf(ch);
                String str2=String.valueOf(ch);
                str2.toUpperCase();
                System.out.print(str2.toUpperCase());
            }

        }

    }

    public static void main(String[] args) {
        Toggle toggle=new Toggle();
        toggle.toggle();
    }
}
