package com.hsbc.travelbooking;

import java.util.Iterator;
import java.util.List;

public class Run {
    public static void main(String[] args) {
        TravelBooking travelBooking=new FlightBooking("123","Satya","Himalayas");
        MapList mapList=new MapList();
        mapList.adddestinationname("Himalayas",travelBooking);

        TravelBooking travelBooking1=new HotelBooking("456","Shubham","Poland");
        mapList.adddestinationname("Poland",travelBooking1);

        List<TravelBooking> b=mapList.list_of_travel("Poland");
        Iterator<TravelBooking> c=b.iterator();
        while (c.hasNext()){
            TravelBooking d=c.next();
            System.out.println(d.getBookingDetails());
        }

    }
}
