package com.hsbc.arraylargest;

public class Arraylargest {

    public void arraylargest(){
        int maximum=0;

        int arr [] = new int []{40,30,60,20,89,1,4};
        for(int i=0;i<arr.length;i++){
            if(arr[i]>maximum){
                maximum=arr[i];
            }
        }
        System.out.println(maximum);

    }

    public static void main(String[] args) {
        Arraylargest arraylargest=new Arraylargest();
        arraylargest.arraylargest();
    }
}
