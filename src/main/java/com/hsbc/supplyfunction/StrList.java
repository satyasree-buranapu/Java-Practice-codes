package com.hsbc.supplyfunction;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StrList {

    Predicate<String> p= s -> {
        return s.contains("a") || s.contains("e") || s.contains("i") || s.contains("o")|| s.contains("u");

    };


    void m1(){
        List<String> words = new ArrayList<>();
        words.add("Hi");
        words.add("Hl");
        words.add("Satya");
        words.add("Bye");
        List<String> l=words.stream().filter(s -> {
            return !(s.contains("a") || s.contains("e") || s.contains("i") || s.contains("o")|| s.contains("u"));

        }).collect(Collectors.toList());
//        Iterator<String> i=l.iterator();
//        while ((i.hasNext())){
//            String j=i.next();
//            System.out.println(j);
//        }

        l.forEach(s -> System.out.println(s));

        words.stream().filter(s -> {
            return !(s.contains("a") || s.contains("e") || s.contains("i") || s.contains("o")|| s.contains("u"));

        }).forEach(s -> System.out.println(s));

        Map<String, String> map = new HashMap<>();
        map.put("!","2");
        map.forEach((s, s2) -> System.out.println(s + s2));

    }

    public static void main(String[] args) {
        StrList strList=new StrList();
        strList.m1();
    }
}
