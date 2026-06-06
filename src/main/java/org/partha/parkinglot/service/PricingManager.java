package org.partha.parkinglot.service;

import org.partha.parkinglot.model.Ticket;
import org.partha.parkinglot.model.VehicleType;

public class PricingManager {

    private final TwoWheelerPricingManager twoWheelerPricingManager;
    private final FourWheelerPricingManager fourWheelerPricingManager;

    public PricingManager(){
        twoWheelerPricingManager = new TwoWheelerPricingManager();
        fourWheelerPricingManager = new FourWheelerPricingManager();
    }

    public Double calculatePrice(Ticket ticket){
        if(ticket.vehicleType().equals(VehicleType.TWO_WHEELER)){
            return twoWheelerPricingManager.calculatePrice(ticket);
        } else if(ticket.vehicleType().equals(VehicleType.FOUR_WHEELER)){
            return fourWheelerPricingManager.calculatePrice(ticket);
        } else {
            throw new IllegalArgumentException("Invalid vehicle type");
        }
    }
}
