package com.hsbc.supplypredicate;

import java.util.function.Predicate;
import java.util.function.Supplier;

public class supplypredicate {
    Supplier<Integer> supply =()->{
        return 4*4;
    };
    Predicate<Integer> evenorodd= i -> {
        return i%2==0;

    };

    public static void main(String[] args) {
        supplypredicate supplypredicate=new supplypredicate();
        Integer i=supplypredicate.supply.get();
        System.out.println(supplypredicate.evenorodd.test(i));

    }
}
