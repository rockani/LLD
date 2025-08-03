package com.ani.parkinglot.service.impl;

import com.ani.parkinglot.model.Bill;
import com.ani.parkinglot.service.PaymentProcessor;

public class PaymentService {
    PaymentProcessor paymentProcessor;
    public PaymentService(PaymentProcessor paymentProcessor){
        this.paymentProcessor = paymentProcessor;
    }

    public void processPayment(Bill bill){
        paymentProcessor.makePayment(bill.getBillAmount());
    }
}
