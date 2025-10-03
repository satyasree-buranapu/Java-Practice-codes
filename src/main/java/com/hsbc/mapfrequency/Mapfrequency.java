package com.hsbc.mapfrequency;

import java.util.HashMap;
import java.util.Map;

public class Mapfrequency {
    public void mapfrequency(){

        Map<Character,Integer>mapfrequency=new HashMap<>();
        String str1="Hello World";
        for(int i=0;i<str1.length();i=i+1){
            char ch= str1.charAt(i);
            if(mapfrequency.containsKey(ch)){
                mapfrequency.get(ch);
                int var= mapfrequency.get(ch);
                var=var+1;
                mapfrequency.put(ch,var);

            } else{
                mapfrequency.put(ch,1);
            }
        }
    mapfrequency.forEach((character, integer) -> System.out.println("character " + character +"Integer " + integer));

    }
    public static void main(String[] args) {
        Mapfrequency mapfrequency=new Mapfrequency();
        mapfrequency.mapfrequency();
    }
}
