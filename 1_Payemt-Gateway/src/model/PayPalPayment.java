package model;

import strategy.Payment;

public class PayPalPayment implements Payment {

    @Override
    public boolean processPayment(PaymentTransaction transaction) {

        System.out.println("Processing PayPal payment...");

        return true;
    }
}
