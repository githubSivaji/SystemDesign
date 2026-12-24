package strategy;

import model.PaymentTransaction;

public class UPIPayment  implements Payment {
    @Override
    public boolean processPayment(PaymentTransaction transaction) {
        System.out.println("Processing UPI payment...");
        System.out.println("Amount: " + transaction.getAmount());
        return true;

    }
}
