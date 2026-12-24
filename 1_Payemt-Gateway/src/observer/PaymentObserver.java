package observer;

import model.PaymentTransaction;

public interface PaymentObserver {
    void onPaymentStatusChanged(PaymentTransaction transaction);
}
