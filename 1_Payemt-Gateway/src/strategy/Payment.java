package strategy;

import model.PaymentTransaction;

public interface Payment {
    boolean processPayment(PaymentTransaction transaction);
}
