package org.partha.parkinglot;

import org.partha.parkinglot.model.ParkingSpot;
import org.partha.parkinglot.model.Vehicle;
import org.partha.parkinglot.model.VehicleType;
import org.partha.parkinglot.service.ParkingBuilding;
import org.partha.parkinglot.service.ParkingLevel;
import org.partha.parkinglot.service.ParkingSpotManager;
import org.partha.parkinglot.service.TwoWheelerParkingSpotManager;
import org.partha.parkinglot.util.HelperUtil;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SpringBootApplication
public class ParkingLotApplication {

    public static void main(String[] args) {
        SpringApplication.run(ParkingLotApplication.class, args);
        runParkingLot();

    }

    private static void runParkingLot(){
        ParkingSpot parkingSpot1 = new ParkingSpot(HelperUtil.generateId(), true);
        ParkingSpot parkingSpot2 = new ParkingSpot(HelperUtil.generateId(), true);
        ParkingSpot parkingSpot3 = new ParkingSpot(HelperUtil.generateId(), true);
        ParkingSpot parkingSpot4 = new ParkingSpot(HelperUtil.generateId(), true);

        ParkingLevel parkingLevel1 = new ParkingLevel(
                HelperUtil.generateId(),
                Map.of(VehicleType.TWO_WHEELER,
                        new TwoWheelerParkingSpotManager(List.of(parkingSpot1)),
                        VehicleType.FOUR_WHEELER,
                        new TwoWheelerParkingSpotManager(List.of(parkingSpot2))));

        ParkingLevel parkingLevel2 = new ParkingLevel(
                HelperUtil.generateId(),
                Map.of(VehicleType.TWO_WHEELER,
                        new TwoWheelerParkingSpotManager(List.of(parkingSpot3)),
                        VehicleType.FOUR_WHEELER,
                        new TwoWheelerParkingSpotManager(List.of(parkingSpot4))));

        ParkingBuilding parkingBuilding = new ParkingBuilding(
                HelperUtil.generateId(), List.of(parkingLevel1, parkingLevel2));

        Vehicle vehicle = new Vehicle(HelperUtil.generateId(), VehicleType.TWO_WHEELER);

        parkingBuilding.entry(vehicle);

        parkingBuilding.exit(vehicle);
    }

}
