package com.hsbc.smallnumberarray;

public class Smallest {
    int[] a;

    public Smallest(int[] a){
        this.a=a;
    }
    public void small(){
        int smallest=Integer.MAX_VALUE;
        for(int i=0;i<=a.length-1;i=i+1){
            if(a.length<a[i]){
                smallest=a.length;
            }
            }
        System.out.println(smallest);
        }

    public static void main(String[] args) {
        Smallest smallest=new Smallest(new int[]{4,2,5,3});
        smallest.small();

        Smallest smallest1=new StrSmallest("4,2,5,3");
        smallest1.small();
    }
}
