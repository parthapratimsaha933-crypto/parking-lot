package org.partha.parkinglot.service;

import org.partha.parkinglot.model.Ticket;
import org.partha.parkinglot.model.VehicleType;

public class FourWheelerPricingManager{

    public Double calculatePrice(Ticket ticket) {
        if(ticket.vehicleType().equals(VehicleType.FOUR_WHEELER)){
            return 100.00;
        } else {
            throw new IllegalArgumentException("Invalid vehicle type");
        }
    }
}
