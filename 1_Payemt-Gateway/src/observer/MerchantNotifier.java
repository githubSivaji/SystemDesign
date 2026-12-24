package observer;

import model.PaymentTransaction;

public class MerchantNotifier implements PaymentObserver {

    @Override
    public void onPaymentStatusChanged(PaymentTransaction transaction) {

        System.out.println(
                "Notifying merchant: Payment " +
                        transaction.getStatus()
        );
    }
}