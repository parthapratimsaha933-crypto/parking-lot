package org.partha.parkinglot.service;

import org.partha.parkinglot.model.Ticket;
import org.partha.parkinglot.model.VehicleType;

public class TwoWheelerPricingManager {

    public Double calculatePrice(Ticket ticket) {
        if(ticket.vehicleType().equals(VehicleType.TWO_WHEELER)){
            return 50.00;
        } else {
            throw new IllegalArgumentException("Invalid vehicle type");
        }

    }
}
