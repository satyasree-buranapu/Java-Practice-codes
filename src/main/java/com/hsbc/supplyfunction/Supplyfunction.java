//package com.hsbc.supplyfunction;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Set;
//import java.util.function.Function;
//import java.util.function.Predicate;
//import java.util.function.Supplier;
//import java.util.stream.Collectors;
//
//public class Supplyfunction {
//    Supplier<Integer> supply=()->{
//        return 50;
//
//    };
//    Function<Integer,Integer> function=(integer)->{
//        return integer*4;
//
//    };
//    Predicate<Integer> i=(integer)->{
//        return integer<100;
//
//    };
//
//    public String m1(){
//        System.out.println("m1");
//        return "";
//    }
//
//    int a = 10;
//
//    public static void main(String[] args) {
//        Supplyfunction supplyfunction=new Supplyfunction();
//
//        10 * 10;
//
//        supplyfunction.m1();
//
//
//
//
//        Integer i=supplyfunction.supply.get();
//        i = supplyfunction.function.apply(i);
//        System.out.println(supplyfunction.i.test(i));
//
//        List<Integer> integers = new ArrayList<>();
//        integers.add(4);
//        integers.add(54);
//        integers.add(3);
//        integers.add(65);
//        integers.add(4);
//
//        int max = integers.stream().reduce(Integer::min).get();
//        System.out.println(max);
//        Set<Integer> list = integers.stream()
//                .map((integer)->{
//                    return integer*4;
//                })
//                .filter((integer)->{
//                    return integer<100;
//
//                })
//                .collect(Collectors.toSet());
//        System.out.println(integers);
//
//    }
//}
