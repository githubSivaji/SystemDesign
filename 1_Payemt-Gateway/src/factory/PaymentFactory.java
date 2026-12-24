package factory;

import enums.PaymentType;
import model.PayPalPayment;
import strategy.CreditCardPayment;
import strategy.Payment;
import strategy.UPIPayment;

public class PaymentFactory {

    public static Payment getPayment(PaymentType paymentType) {

        switch (paymentType) {

            case UPI:
                return new UPIPayment();

            case CREDIT_CARD:
                return new CreditCardPayment();

            case PAYPAL:
                return new PayPalPayment();

            default:
                throw new IllegalArgumentException("Invalid payment type");
        }
    }
}
