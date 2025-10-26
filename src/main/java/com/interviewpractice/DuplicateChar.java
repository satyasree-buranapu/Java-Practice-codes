package com.interviewpractice;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class DuplicateChar {

    public void removeDup(String str){
        StringBuilder builder = new StringBuilder();
        Set<Character> set = new LinkedHashSet<>();
        for (int i = 0; i<str.length(); ++i){
            char ch = str.charAt(i);
            set.add(ch);
        }

        for(Character ch: set){
            builder.append(ch);
        }

        System.out.println(builder);

    }

    public static void main(String[] args) {
        new DuplicateChar().removeDup("Satyasa".toLowerCase());
    }
}
