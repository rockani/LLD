package com.ani.parkinglot;

import com.ani.parkinglot.model.*;
import com.ani.parkinglot.service.impl.PaymentService;
import com.ani.parkinglot.util.BillCalculator;
import com.ani.parkinglot.util.TicketGenerator;

public class SlotController {

    Vehicle vehicle;
    ParkingLot parkingLot;

    SlotAssigner slotAssigner;
    Payment payment;
    PaymentService paymentService;
    TicketGenerator ticketGenerator;
    public SlotController(Vehicle vehicle, ParkingLot parkingLot, SlotAssigner slotAssigner,
                          Payment payment, PaymentService paymentService, TicketGenerator ticketGenerator) {
        this.vehicle = vehicle;
        this.parkingLot = parkingLot;
        this.slotAssigner = slotAssigner;
        this.payment = payment;
        this.paymentService = paymentService;
        this.ticketGenerator = ticketGenerator;
    }


    public Slot findParkingSlot(){
        Slot slot = slotAssigner.assignSlot();
        System.out.println("Assigned Slot : " + slot.getSlotId() + " floor : " + slot.getFloorId());
        Ticket ticket = ticketGenerator.generateTicket(slot,vehicle);
        BillCalculator billCalculator = new BillCalculator();
        Bill bill = billCalculator.calcuateBill(ticket);
        initiatePaymentProcess(bill);
        return slot;
    }


    public void initiatePaymentProcess(Bill bill){
        paymentService.processPayment(bill);
    }

}
