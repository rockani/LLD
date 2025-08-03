package com.ani.parkinglot.model;

import java.util.Date;

public class Bill {
    String billId;

    public String getBillId() {
        return billId;
    }

    public Date getEntryTime() {
        return entryTime;
    }

    public Date getExitTime() {
        return exitTime;
    }

    public int getBillAmount() {
        return billAmount;
    }

    Date entryTime;
    Date exitTime;
    int billAmount;

    public Bill(String billId, Date entryTime, Date exitTime, int billAmount) {
        this.billId = billId;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        this.billAmount = billAmount;
    }
}
