package com.hsbc.mapbasic;

import java.util.HashMap;
import java.util.Map;

public class Mapbasic {
    public void map() {
        Map<String, Integer> map1 = new HashMap<>();
        map1.put("K1", 3);
        map1.put("K2", 4);
        map1.put("K3", 5);

        //-----> to get
        Integer value = map1.get("K2");
        System.out.println(value);

        //------> to contains
        boolean value1 = map1.containsKey("K3");
        System.out.println(value1);

        //--------->to remove

        Integer value2 = map1.remove("K1");
        System.out.println(value2);

    }
    public static void main(String[] args) {
        Mapbasic mapbasic=new Mapbasic();
        mapbasic.map();


    }
}

