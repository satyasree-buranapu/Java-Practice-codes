package com.hsbc.travelbooking;

import com.hsbc.employeemanagment.Maplist;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapList {
    Map<String, List<TravelBooking>> maptravel=new HashMap<>();
    public void adddestinationname(String destinationname,TravelBooking travelBooking){
        List<TravelBooking> a =new ArrayList<>();
        a.add(travelBooking);
        maptravel.put(destinationname,a);
    }
    public List<TravelBooking> list_of_travel(String destinationname){
        return maptravel.get(destinationname);
    }
}
