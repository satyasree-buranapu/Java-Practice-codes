package com.hsbc.shape;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Run {

    public static void main(String[] args) {
        Shape  shape = new Circle(20);
        shape.calculateArea();

        Shape shape1=new Rectangle(3,7);
        shape1.calculateArea();

        Shape shape2 = () -> {
            System.out.println("are");
        };
        shape2.calculateArea();

        Animal animal = (a) -> {
            System.out.println("Value" + a);
            return 1;
        };

        Consumer<Integer> animal1 = (a) -> {
            System.out.println(a);
        };


        Supplier<Integer> nu = () -> {
            return 10;
        };

        Predicate<Integer> filter = (no) -> {
            return no%2 ==0;
        };

        Function<Integer, String> function = no -> {
            return no+"returm";
        };

        int val = animal.count("Satya");
        System.out.println(val);
        List<Integer> num = new ArrayList<>();
        num.add(1);
        num.add(2);
        num.add(3);
        num.add(4);
        num.add(5);
        num.add(6);
        List<Integer> a = num.stream().filter(filter).collect(Collectors.toList());

    }
}
