package com.ani.parkinglot.service.impl;

import com.ani.parkinglot.service.PaymentProcessor;

public class UpiPaymentProcessor implements PaymentProcessor {
    @Override
    public void makePayment(int billAmount) {
        System.out.println("UPI Payment Made");
    }
}
