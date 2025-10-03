package com.hsbc.mapunique;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Mapunique {
    public void mapunique() {
        String str = "Hi my name is z";

        Map<Character, Integer> mapunique = new HashMap<>();
        for (int i = 0; i < str.length() - 1; i++) {
            int count = 1;
            char ch = str.charAt(i);
            if (mapunique.containsKey(ch)) {
                count = mapunique.get(ch);
                count = count + 1;
                mapunique.put(ch, count);
            }
            else {
                mapunique.put(ch,count);
            }
        }

        Set<Map.Entry<Character, Integer>> entry = mapunique.entrySet();
        Iterator<Map.Entry<Character, Integer>> a=entry.iterator();
        while (a.hasNext()){
            Map.Entry<Character, Integer> en = a.next();
            if(en.getValue() == 1){
                System.out.println(en.getKey());
            }
        }

    }

    public static void main(String[] args) {
        Mapunique mapunique=new Mapunique();
        mapunique.mapunique();
    }
}

