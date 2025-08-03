package com.ani.parkinglot.util;

import com.ani.parkinglot.model.Bill;
import com.ani.parkinglot.model.Ticket;

import java.util.Date;

public class BillCalculator {

    public Bill calcuateBill(Ticket ticket) {
        Date exitTime = new Date();

        return new Bill("123",ticket.getEntryTime(),exitTime,
                (exitTime.getHours()-ticket.getEntryTime().getHours())*10);

    }
}
