package com.ani.parkinglot.service.impl;

import com.ani.parkinglot.service.PaymentProcessor;

public class CardPaymentProcessor implements PaymentProcessor {
    @Override
    public void makePayment(int billAmount) {
        System.out.println("Card Payment Made");
    }
}
