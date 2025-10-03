package com.hsbc.travelbooking;

public abstract class TravelBooking {
    String bookingId;
    String travelerName;
    String destination;

    public TravelBooking(String bookingId,String travelerName,String destination){
        this.bookingId=bookingId;
        this.travelerName=travelerName;
        this.destination=destination;

    }
    public abstract String getBookingDetails();
}
