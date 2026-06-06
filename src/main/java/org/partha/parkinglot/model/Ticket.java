package org.partha.parkinglot.model;

public record Ticket(
        String ticketId,
        String buildingId,
        String levelId,
        String spotId,
        VehicleType vehicleType) { }
