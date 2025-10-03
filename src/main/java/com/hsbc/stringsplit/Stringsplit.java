package com.hsbc.stringsplit;

public class Stringsplit {
    public void stringsplit(){
        String arr = "40,30,60,20,89,1,4";
        String[] number=arr.split(",");
        int max=0;

        for(int i=0;i<number.length;i++){
            int element=Integer.parseInt(number[i]);
            if(element>max){
                max=element;
            }
        }
        System.out.println(max);
    }

    public static void main(String[] args) {
        Stringsplit stringsplit=new Stringsplit();
        stringsplit.stringsplit();
    }
}
