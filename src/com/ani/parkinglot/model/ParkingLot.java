package com.ani.parkinglot.model;

import java.util.List;

public class ParkingLot {
    public List<Floor> getFloors() {
        return floors;
    }

    public void setFloors(List<Floor> floors) {
        this.floors = floors;
    }

    List<Floor> floors;
}
