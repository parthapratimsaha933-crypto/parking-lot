package org.partha.parkinglot.service;

import org.partha.parkinglot.model.ParkingSpot;
import org.partha.parkinglot.model.Ticket;

import java.util.List;

public class FourWheelerParkingSpotManager implements ParkingSpotManager{

    private final List<ParkingSpot> parkingSpots;

    public FourWheelerParkingSpotManager(List<ParkingSpot> parkingSpots){
        this.parkingSpots = parkingSpots;
    }

    @Override
    public ParkingSpot getAvailableParking() {
        return parkingSpots.stream()
                .filter(ParkingSpot::getAvailable)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Boolean reserveParking(String parkingId) {
        ParkingSpot parkingSpot = parkingSpots.stream()
                .filter(parking -> parking.getSpotId().equals(parkingId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid parking id"));
        if(!parkingSpot.getAvailable()){
            return false;
        } else {
            parkingSpot.setAvailable(false);
            return true;
        }
    }

    @Override
    public Boolean releaseParking(Ticket ticket) {
        ParkingSpot parkingSpot = parkingSpots.stream()
                .filter(parking -> parking.getSpotId().equals(ticket.spotId()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid parking id"));
        parkingSpot.setAvailable(true);
        System.out.println("Successfully release the spot");
        return true;
    }
}
