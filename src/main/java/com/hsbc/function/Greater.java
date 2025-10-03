package com.hsbc.function;

import java.util.ArrayList;
import java.util.List;

public class Greater {
    public void m1() {
        List<Integer> l = new ArrayList<>();
        l.add(10);
        l.add(200);
        l.add(30);
        l.add(400);
        l.stream().filter(integer -> {
            return integer>=100;
        } ).forEach(integer -> {
            System.out.println(integer);
        });

    }

    public static void main(String[] args) {
        Greater greater=new Greater();
        greater.m1();
    }

}
