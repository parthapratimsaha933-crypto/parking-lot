package org.partha.parkinglot.model;

public class ParkingSpot {
    private String spotId;
    private Boolean isAvailable;

    public ParkingSpot(String spotId, Boolean isAvailable) {
        this.spotId = spotId;
        this.isAvailable = isAvailable;
    }

    public String getSpotId() {
        return spotId;
    }

    public void setSpotId(String spotId) {
        this.spotId = spotId;
    }

    public Boolean getAvailable() {
        return isAvailable;
    }

    public void setAvailable(Boolean available) {
        isAvailable = available;
    }
}
