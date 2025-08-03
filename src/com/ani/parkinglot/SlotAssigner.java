package com.ani.parkinglot;

import com.ani.parkinglot.model.*;

import java.util.Date;

public class SlotAssigner {
    ParkingLot parkingLot;
    Vehicle vehicle;
    Date validTill;
    public SlotAssigner(ParkingLot parkingLot, Vehicle vehicle, Date validTill){
        this.parkingLot = parkingLot;
        this.vehicle = vehicle;
        this.validTill = validTill;
    }

    public Slot assignSlot(){

        for(Floor floor: this.parkingLot.getFloors()){
            if(vehicle.getVehicleType().equals(VehicleType.FourWheeler) && floor.getSlots().size()-2>=floor.getNextAvailableFourWheelerSlot()){
                floor.setNextAvailableFourWheelerSlot(floor.getNextAvailableFourWheelerSlot()+1);
                return floor.getSlots().get(floor.getNextAvailableFourWheelerSlot());
            }else if(vehicle.getVehicleType().equals(VehicleType.TwoWheeler) && floor.getNextAvailableTwoWheelerSlot()<=2){
                floor.setNextAvailableTwoWheelerSlot(floor.getNextAvailableTwoWheelerSlot()+1);
                return floor.getSlots().get(floor.getNextAvailableTwoWheelerSlot());
            }else if(vehicle.getVehicleType().equals(VehicleType.HeavyVehicle) && floor.getNextAvailableFourWheelerSlot()==0){
                floor.setNextAvailableFourWheelerSlot(floor.getNextAvailableFourWheelerSlot()+1);
                return floor.getSlots().getFirst();
            }
        }

        return null;
    }

}
