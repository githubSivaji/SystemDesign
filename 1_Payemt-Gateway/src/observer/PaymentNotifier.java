package observer;

import model.PaymentTransaction;

import java.util.ArrayList;
import java.util.List;

public class PaymentNotifier {

    private List<PaymentObserver> observers = new ArrayList<>();

    public void addObserver(PaymentObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers(PaymentTransaction transaction) {

        for (PaymentObserver observer : observers) {
            observer.onPaymentStatusChanged(transaction);
        }
    }
}