package com.ani.parkinglot.model;

public class Vehicle {
    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public long getRegistrationNumber() {
        return registrationNumber;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public void setRegistrationNumber(long registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public String getColour() {
        return colour;
    }

    VehicleType vehicleType;
    long registrationNumber;
    String colour;
}
