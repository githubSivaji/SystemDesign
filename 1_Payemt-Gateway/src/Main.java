import enums.PaymentType;
import model.PaymentRequest;
import model.PaymentTransaction;
import model.Merchant;
import observer.PaymentNotifier;
import observer.CustomerNotifier;
import observer.MerchantNotifier;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        // 1. Register merchant
        MerchantRepository merchantRepository = new MerchantRepository();

        Merchant merchant = new Merchant(
                "MERCHANT101",
                "ABC Store",
                "abc@gmail.com",
                "9876543210"
        );

        merchantRepository.save(merchant);

        // 2. Create payment request
        PaymentRequest request = new PaymentRequest(
                "USER101",
                "MERCHANT101",
                new BigDecimal("5000.00"),
                PaymentType.UPI,
                "IDEMPOTENCY101"
        );

        // 3. Register observers
        PaymentNotifier notifier = new PaymentNotifier();
        notifier.addObserver(new CustomerNotifier());
        notifier.addObserver(new MerchantNotifier());

        // 4. Initialize service
        PaymentService service = new PaymentService(
                notifier,
                merchantRepository
        );

        // 5. Process payment
        PaymentTransaction transaction = service.makePayment(request);

        // 6. Display result
        System.out.println("\n---- Payment Details ----");
        System.out.println("Transaction ID: " + transaction.getTransactionId());
        System.out.println("Amount: " + transaction.getAmount());
        System.out.println("Payment Type: " + transaction.getPaymentType());
        System.out.println("Status: " + transaction.getStatus());
        System.out.println("Attempts: " + transaction.getAttemptCount());
    }
}