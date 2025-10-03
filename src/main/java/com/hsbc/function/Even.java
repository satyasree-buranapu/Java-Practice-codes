package com.hsbc.function;

import java.util.ArrayList;
import java.util.List;

public class Even {
    public void m1(){
        List<Integer> number=new ArrayList<>();
        number.add(8);
        number.add(9);
        number.add(3);
        number.add(5);
        number.stream().filter(integer -> {
            return integer%2==0;

        }).forEach(integer -> {
            System.out.println(integer);
        });

        }
    public static void main(String[] args) {
        Even even=new Even();
        even.m1();
    }
    }


