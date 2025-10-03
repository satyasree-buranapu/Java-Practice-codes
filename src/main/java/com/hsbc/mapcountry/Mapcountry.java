package com.hsbc.mapcountry;

import javax.imageio.stream.ImageInputStream;
import java.util.HashMap;
import java.util.Map;

public class Mapcountry {

    Map<String,String>map1=new HashMap();
    public Mapcountry(){
        map1.put("India","Delhi");
        map1.put("France","Paris");
        map1.put("Pakistan","Islamabad");
        map1.put("Uk","London");
        map1.put("USA","Washington");

    }
    public void Findcaptial(String countryname){
        if(map1.containsKey(countryname)){
            map1.get(countryname);
            String var=map1.get(countryname);
            System.out.println(var);
        }else {
            System.out.println("Country not found");
        }

    }

    public static void main(String[] args) {
        Mapcountry mapcountry=new Mapcountry();
        mapcountry.Findcaptial("USA");
    }

}
