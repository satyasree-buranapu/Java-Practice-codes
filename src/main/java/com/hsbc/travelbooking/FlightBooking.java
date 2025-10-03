package com.hsbc.travelbooking;

public class FlightBooking extends TravelBooking{
    public FlightBooking(String bookingId, String travelerName, String destination) {
        super(bookingId, travelerName, destination);
    }

    @Override
    public String getBookingDetails() {
        return "bookingId " +bookingId +"travelerName "+travelerName+"destination "+destination;
    }
}
