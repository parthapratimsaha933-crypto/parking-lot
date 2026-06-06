package org.partha.parkinglot.service;

import org.partha.parkinglot.model.ParkingSpot;
import org.partha.parkinglot.model.Ticket;

public interface ParkingSpotManager {

    ParkingSpot getAvailableParking();

    Boolean reserveParking(String parkingId);

    Boolean releaseParking(Ticket ticket);
}
