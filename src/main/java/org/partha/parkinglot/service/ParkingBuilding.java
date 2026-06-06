package org.partha.parkinglot.service;

import org.partha.parkinglot.model.Ticket;
import org.partha.parkinglot.model.Vehicle;

import java.util.List;

public class ParkingBuilding {

   private final String buildingId;

   private final List<ParkingLevel> parkingLevels;

   private final PricingManager pricingManager;

   private final PaymentService paymentService;

   public ParkingBuilding(String buildingId, List<ParkingLevel> parkingLevels){
      this.buildingId = buildingId;
      this.parkingLevels = parkingLevels;
      this.pricingManager = new PricingManager();
      this.paymentService = new PaymentService();
   }

   public void entry(Vehicle vehicle){
      ParkingLevel parkingLevel = parkingLevels.stream()
              .filter(level ->
                      level.checkParkingAvailability(vehicle.getVehicleType()))
              .findFirst().orElse(null);
      if(parkingLevel == null){
         throw new IllegalArgumentException("Sorry! There is no available parking");
      }
      Ticket ticket = parkingLevel.reservedParking(buildingId, vehicle.getVehicleType());
      vehicle.setTicket(ticket);
      System.out.println("Vehicle entered successfully...");
   }

   public void exit(Vehicle vehicle){
      if(vehicle.getTicket() == null){
         throw new IllegalArgumentException("Can't exit without ticket");
      }
      Double amount = pricingManager.calculatePrice(vehicle.getTicket());
      Boolean isPaymentDone = paymentService.processPayment(amount);
      if(isPaymentDone){
         ParkingLevel parkingLevel = parkingLevels.stream()
                 .filter(level -> level.getLevelId().equals(vehicle.getTicket().levelId()))
                 .findFirst()
                 .orElseThrow(() -> new IllegalArgumentException("Invalid level id"));
         Boolean isSpotRelease = parkingLevel.releaseParking(vehicle.getTicket());
         if(!isSpotRelease){
            throw new IllegalArgumentException("Not able to release spot please retry");
         }
      } else {
         throw new IllegalArgumentException("Payment is not successful please retry");
      }
      System.out.println("Vehicle exit successfully");
   }

}
