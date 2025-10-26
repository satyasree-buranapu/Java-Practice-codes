package com.hsbc.duplicate;

public class Duplicate {

    public void duplicate(){
        String str="SATYA";
        str.length();
        int length=str.length();
        for(int i=1; i<=length-1; i++){
            int CurrentIndex=i;
            int previousIndex=i-1;
            char ch=str.charAt(CurrentIndex);
            char ch1=str.charAt(previousIndex);
            if(ch==ch1){
                System.out.println("Duplicate");
            }
            else{
                System.out.println("Not Duplicate");
            }
        }

    }

    public static void main(String[] args) {
        Duplicate duplicate=new Duplicate();
        duplicate.duplicate();
    }
}
