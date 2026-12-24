package strategy;

import model.PaymentTransaction;

public class CreditCardPayment implements Payment {

    @Override
    public boolean processPayment(PaymentTransaction transaction) {

        System.out.println("Processing Credit Card payment...");

        return true;
    }
}
