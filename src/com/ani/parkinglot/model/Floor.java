package com.ani.parkinglot.model;

import java.util.List;

public class Floor {
    public List<Slot> getSlots() {
        return slots;
    }

    public String getFloorId() {
        return floorId;
    }

    public void setFloorId(String floorId) {
        this.floorId = floorId;
    }

    String floorId;
    List<Slot> slots;
    private Integer nextAvailableTwoWheelerSlot = 1;
    private Integer nextAvailableFourWheelerSlot = 3;

    public void setSlots(List<Slot> slots) {
        this.slots = slots;
    }

    private boolean isHeavyVehicleSlotOccupied = false;

    public  Integer getNextAvailableFourWheelerSlot() {
        return nextAvailableFourWheelerSlot;
    }

    public  void setNextAvailableFourWheelerSlot(Integer nextAvailableFourWheelerSlot) {
        this.nextAvailableFourWheelerSlot = nextAvailableFourWheelerSlot;
    }

    public  Integer getNextAvailableTwoWheelerSlot() {
        return nextAvailableTwoWheelerSlot;
    }

    public  void setNextAvailableTwoWheelerSlot(Integer nextAvailableTwoWheelerSlot) {
        this.nextAvailableTwoWheelerSlot = nextAvailableTwoWheelerSlot;
    }

    public boolean isHeavyVehicleSlotOccupied() {
        return isHeavyVehicleSlotOccupied;
    }

    public void setHeavyVehicleSlotOccupied(boolean heavyVehicleSlotOccupied) {
        isHeavyVehicleSlotOccupied = heavyVehicleSlotOccupied;
    }
}
