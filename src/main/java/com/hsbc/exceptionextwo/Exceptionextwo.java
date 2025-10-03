package com.hsbc.exceptionextwo;

import java.util.InputMismatchException;

public class Exceptionextwo {
    int[] arr=new int[5];
    int[] a={10,20,30,40,50};
    public void exceptionextwo(String index){
        try{
            int i=Integer.parseInt(index);
            System.out.println(a[i]);

        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("index is invalid");
        }catch (InputMismatchException e){
            System.out.println("user enter non-integer");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    public static void main(String[] args) {
        Exceptionextwo exceptionextwo=new Exceptionextwo();
        exceptionextwo.exceptionextwo("Satya");
    }

}
