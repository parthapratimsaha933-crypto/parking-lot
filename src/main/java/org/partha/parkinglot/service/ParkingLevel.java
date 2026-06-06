package org.partha.parkinglot.service;

import org.partha.parkinglot.model.ParkingSpot;
import org.partha.parkinglot.model.Ticket;
import org.partha.parkinglot.model.VehicleType;
import org.partha.parkinglot.util.HelperUtil;


import java.util.Map;

public class ParkingLevel{
    private final String levelId;
    private final Map<VehicleType, ParkingSpotManager> parkingSpots;

    public ParkingLevel(String levelId, Map<VehicleType, ParkingSpotManager> parkingSpots){
        this.levelId = levelId;
        this.parkingSpots = parkingSpots;
    }

    public Boolean checkParkingAvailability(VehicleType vehicleType){
        ParkingSpotManager parkingSpotManager = parkingSpots.get(vehicleType);
        if(parkingSpotManager == null){
            return false;
        }
        ParkingSpot parkingSpot = parkingSpotManager.getAvailableParking();
        return parkingSpot != null;
    }

    public Ticket reservedParking(String buildingId, VehicleType vehicleType) {
        ParkingSpotManager parkingSpotManager = parkingSpots.get(vehicleType);
        if(parkingSpotManager == null){
            throw new IllegalArgumentException("Invalid vehicle type for this parking level");
        }
        synchronized (parkingSpotManager){
            ParkingSpot parkingSpot = parkingSpotManager.getAvailableParking();
            if(parkingSpot == null){
                throw new IllegalArgumentException("All parking are book in this level for this vehicle type");
            }
            Boolean isReserved = parkingSpotManager.reserveParking(parkingSpot.getSpotId());
            if(isReserved){
                return new Ticket(
                        HelperUtil.generateId(),
                        buildingId,
                        this.levelId,
                        parkingSpot.getSpotId(),
                        vehicleType);

            } else {
                throw new IllegalArgumentException("Unable to reserved");
            }
        }
    }

    public Boolean releaseParking(Ticket ticket){
        ParkingSpotManager parkingSpotManager = parkingSpots.get(ticket.vehicleType());
        if(parkingSpotManager == null){
            throw new IllegalArgumentException("Invalid vehicle type for this parking level");
        }
        return parkingSpotManager.releaseParking(ticket);
    }

    public String getLevelId(){
        return this.levelId;
    }
}
