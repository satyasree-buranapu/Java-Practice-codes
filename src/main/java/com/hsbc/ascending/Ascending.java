package com.hsbc.ascending;

public class Ascending {
    public void ascending(){
        int arr [] = new int[] {5,6,2,1};

        for(int i=1;i<= arr.length-1;i++){
            int currindex=i;
            for (int j= arr.length-1;j>=0;j--){
                if(arr[currindex]<arr[j]){
                    int swap=arr[currindex];
                    arr[currindex]=arr[j];
                    arr[j]=swap;
                    currindex--;
                }

            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
    public static void main(String[] args) {
        Ascending ascending=new Ascending();
        ascending.ascending();
    }
}
