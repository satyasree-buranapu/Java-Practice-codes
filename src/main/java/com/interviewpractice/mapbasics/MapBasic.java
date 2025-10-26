package com.interviewpractice.mapbasics;

import java.util.HashMap;
import java.util.Map;

public class MapBasic{

    public void map(){
        Map<String,Integer> map1=new HashMap<>();
        map1.put("K1",10);
        map1.put("K2",20);
        map1.put("K3",30);

        Integer value1=map1.get("K1");
        System.out.println(value1);

        boolean value2= map1.containsKey("K2");
        System.out.println(value2);

        Integer value3=map1.remove("K3");
        System.out.println(value3);
    }

    public static void main(String[] args) {
        MapBasic mapBasic=new MapBasic();
        mapBasic.map();
    }
}
