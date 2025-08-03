package com.ani.parkinglot.util;

import com.ani.parkinglot.model.Slot;
import com.ani.parkinglot.model.Ticket;
import com.ani.parkinglot.model.Vehicle;

import java.util.Date;

public class TicketGenerator {
    public Ticket generateTicket(Slot slot, Vehicle vehicle){
        Ticket ticket = new Ticket();
        ticket.setTicketId("123456");
        ticket.setSlotId(slot.getSlotId());
        ticket.setEntryTime(new Date());
        ticket.setVehicle(vehicle);
        return ticket;
    }
}
