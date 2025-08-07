package com.example.playconnect;

public class VenueModel
{
    private String VenueName, VenueAddress, VenueDescription, VenuePrice;
    private String VenueImage;
    public VenueModel()
    {
    }
    public VenueModel(String venueName, String venueAddress, String venueDescription, String venuePrice, String venueImage)
    {
        VenueName = venueName;
        VenueAddress = venueAddress;
        VenueDescription = venueDescription;
        VenuePrice = venuePrice;
        VenueImage = venueImage;
    }

    public String getVenueName()
    {
        return VenueName;
    }

    public void setVenueName(String venueName)
    {
        VenueName = venueName;
    }

    public String getVenueAddress()
    {
        return VenueAddress;
    }

    public void setVenueAddress(String venueAddress)
    {
        VenueAddress = venueAddress;
    }

    public String getVenueDescription()
    {
        return VenueDescription;
    }

    public void setVenueDescription(String venueDescription)
    {
        VenueDescription = venueDescription;
    }

    public String getVenuePrice()
    {
        return VenuePrice;
    }

    public void setVenuePrice(String venuePrice)
    {
        VenuePrice = venuePrice;
    }

    public String getVenueImage()
    {
        return VenueImage;
    }

    public void setVenueImage(String venueImage)
    {
        VenueImage = venueImage;
    }
}
