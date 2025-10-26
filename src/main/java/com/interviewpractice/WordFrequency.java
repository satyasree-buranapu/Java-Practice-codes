package com.interviewpractice;

import java.util.HashMap;
import java.util.Map;

public class WordFrequency {

    public void WordFrequency(){
        String str="Hi Hello Hi how";
        int length=str.length();

        str.split(" ");
        String[] s=str.split(" ");

        Map<String,Integer> map=new HashMap<>();
        for(int i=0;i<=s.length-1;i++){
            if(map.containsKey(s[i])){
                map.get(s[i]);
                int a=map.get(s[i]);
                a++;
                map.put(s[i],a);
            }else{
                map.put(s[i],1);
            }
        }
        System.out.println(map);

    }

    public static void main(String[] args) {
        WordFrequency wordFrequency=new WordFrequency();
        wordFrequency.WordFrequency();
    }
}
