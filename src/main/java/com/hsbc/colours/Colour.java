package com.hsbc.colours;

import java.util.*;

public class Colour {
    public int colour(String colour){
        Map<String,Integer>map=new HashMap<>();
        List<String>list=new ArrayList<>();
        String str = "Blue=5,Green=3,Yellow=1";
        int maxPoints=-1;
        String maxColour="";
        String[] split=str.split(",");
        for(int i=0;i<split.length;i++) {
            String s = split[i];
            String[] splitS = s.split("=");
            // System.out.println(splitS[1]);
            int points = Integer.parseInt(splitS[1]);
            map.put(splitS[0],points);
            list.add(splitS[0]);
//            if(points>maxPoints){
//                maxPoints=points;
//                maxColour=splitS[0];
//            }
//        }
//        System.out.println(maxColour);
//
        }
        Collections.sort(list);
        Iterator<String> iterator=list.iterator();
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
        return map.get(colour);
    }

    public static void main(String[] args) {
        Colour colour=new Colour();
        colour.colour("Yellow");
        int point=colour.colour("Yellow");
        System.out.println(point);
    }
}
