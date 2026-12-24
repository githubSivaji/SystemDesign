import enums.PaymentStatus;
import factory.PaymentFactory;
import model.PaymentRequest;
import model.PaymentTransaction;
import observer.PaymentNotifier;
import strategy.Payment;

public class PaymentService {
    private PaymentNotifier notifier;
    private MerchantRepository merchantRepository;
    public PaymentService(
            PaymentNotifier notifier,
            MerchantRepository merchantRepository) {

        this.notifier = notifier;
        this.merchantRepository = merchantRepository;
    }
    private boolean processWithRetry(
            Payment payment,
            PaymentTransaction transaction) {

        int maxAttempts = 3;

        for (int i = 1; i <= maxAttempts; i++) {

            transaction.incrementAttemptCount();

            boolean success = payment.processPayment(transaction);

            if (success) {
                return true;
            }

            System.out.println("Payment failed. Attempt: " + i);
        }

        return false;
    }
    public PaymentTransaction makePayment(PaymentRequest request) {





        // 2. Create transaction
        PaymentTransaction transaction = new PaymentTransaction(
                request.getUserId(),
                request.getMerchantId(),
                request.getAmount(),
                request.getPaymentType()
        );

        // 3. Select payment strategy
        Payment payment = PaymentFactory.getPayment(request.getPaymentType());

        // 4. Update status
        transaction.updateStatus(PaymentStatus.PROCESSING);

        // 5. Process with retry
        boolean success = processWithRetry(payment, transaction);

        // 6. Update final status
        transaction.updateStatus(
                success ? PaymentStatus.SUCCESS : PaymentStatus.FAILED
        );

        // 7. Notify observers
        notifier.notifyObservers(transaction);

        return transaction;
    }
}
