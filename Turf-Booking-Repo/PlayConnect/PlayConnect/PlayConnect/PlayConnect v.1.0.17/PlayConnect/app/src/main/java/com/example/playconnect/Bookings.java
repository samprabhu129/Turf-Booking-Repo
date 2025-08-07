package com.example.playconnect;

import java.util.Date;

public class Bookings {

    private String venueName, venuePrice, venueTime, venueDate;

    public Bookings() {
    }


    public Bookings(String venueName, String venuePrice, String venueTime, String venueDate) {
        this.venueName = venueName;
        this.venuePrice = venuePrice;
        this.venueTime = venueTime;
        this.venueDate = venueDate;
    }

    public String getVenueName() {
        return venueName;
    }

    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }

    public String getVenuePrice() {
        return venuePrice;
    }

    public void setVenuePrice(String venuePrice) {
        this.venuePrice = venuePrice;
    }

    public String getVenueTime() {
        return venueTime;
    }

    public void setVenueTime(String venueTime) {
        this.venueTime = venueTime;
    }

    public String getVenueDate() {
        return venueDate;
    }

    public void setVenueDate(String venueDate) {
        this.venueDate = venueDate;
    }




}

