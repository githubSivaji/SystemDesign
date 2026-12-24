package observer;

import model.PaymentTransaction;

public class CustomerNotifier implements PaymentObserver {

    @Override
    public void onPaymentStatusChanged(PaymentTransaction transaction) {

        System.out.println(
                "Notifying customer: Payment " +
                        transaction.getStatus()
        );
    }
}
