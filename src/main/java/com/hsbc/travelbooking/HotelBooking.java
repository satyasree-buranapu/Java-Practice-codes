package com.hsbc.travelbooking;

public class HotelBooking extends TravelBooking{
    public HotelBooking(String bookingId, String travelerName, String destination) {
        super(bookingId, travelerName, destination);
    }

    @Override
    public String getBookingDetails() {
        return "bookingId " +bookingId +"travelerName "+travelerName+"destination "+destination;
    }
}
