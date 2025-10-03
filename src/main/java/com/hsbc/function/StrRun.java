package com.hsbc.function;

import java.util.function.Predicate;
import java.util.function.Supplier;

public class StrRun {

    Supplier<String> supply = () -> {
        return "Satya";
    };

    Predicate<String> vowelCheck  = s -> {
        return s.contains("a") || s.contains("e") || s.contains("i")|| s.contains("o")|| s.contains("u");
    };

    public static void main(String[] args) {
        StrRun  strRun = new StrRun();
        String s = strRun.supply.get();
        System.out.println(strRun.vowelCheck.test(s));
    }
}
