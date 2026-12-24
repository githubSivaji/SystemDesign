# Payment Gateway – Low-Level Design (LLD)

**Language:** Core Java 17  
**Difficulty:** Medium  
**Architecture:** Object-Oriented Design  
**Storage:** In-memory collections  
**Framework:** No Spring Boot or external dependencies

---

## 1. Problem Statement

Design a simplified Payment Gateway that allows customers to make payments to merchants using multiple payment methods, such as UPI, Credit Card, and PayPal.

The system should process payments through the appropriate payment processor, maintain transaction records, retry failed payments, and notify customers and merchants about the final payment status.

The design should be extensible so that new payment methods and notification mechanisms can be added without modifying the entire payment workflow.

---

## 2. Requirements

### 2.1 Functional Requirements

| # | Requirement | Description |
|---|---|---|
| 1 | Merchant Management | Register merchants and maintain merchant details. |
| 2 | Payment Request | Customers can initiate payments to registered merchants. |
| 3 | Multiple Payment Methods | Support UPI, Credit Card, and PayPal. |
| 4 | Payment Processing | Process payments using the selected payment method. |
| 5 | Payment Retry | Retry failed payment attempts up to 3 times. |
| 6 | Transaction Management | Generate unique transaction IDs and maintain payment records. |
| 7 | Payment Status | Maintain PENDING, PROCESSING, SUCCESS, and FAILED statuses. |
| 8 | Customer Notification | Notify customers about the final payment status. |
| 9 | Merchant Notification | Notify merchants about successful or failed payments. |
| 10 | Idempotency | Prevent duplicate transactions when the same logical payment request is submitted multiple times. |

**Implementation scope:** The initial version implements merchant management, payment processing, retry handling, transaction tracking, and notifications. Idempotency is a planned enhancement.

### 2.2 Non-Functional Requirements

1. **Extensibility:** New payment methods should be easy to introduce.
2. **Maintainability:** Separate payment processing, transaction management, and notification responsibilities.
3. **Reliability:** A failed attempt should not immediately mark the entire payment as failed.
4. **Data Accuracy:** Use `BigDecimal` for monetary calculations.
5. **Testability:** Payment processors should be independently testable.
6. **Thread Safety:** Shared data structures should support concurrent access when required.
7. **Security:** Sensitive payment credentials should not be stored in plain text.

### 2.3 Business Rules

1. Only registered and active merchants can receive payments.
2. Payment amount must be greater than zero.
3. Each transaction must have a unique transaction ID.
4. A transaction starts with PENDING status.
5. The transaction moves to PROCESSING before payment execution.
6. The system allows a maximum of three payment attempts.
7. If any attempt succeeds, the transaction becomes SUCCESS.
8. If all attempts fail, the transaction becomes FAILED.
9. Customer and merchant notifications are sent after the final status is determined.
10. The same idempotency key should represent the same logical payment.

---

## 3. Core Entities

### 3.1 User

Represents the customer initiating the payment.

| Attribute | Data Type | Description |
|---|---|---|
| userId | String | Unique customer ID |
| name | String | Customer name |

A separate User repository is optional in the initial implementation.

### 3.2 Merchant

Represents the business receiving the payment.

| Attribute | Data Type | Description |
|---|---|---|
| merchantId | String | Unique merchant ID |
| merchantName | String | Merchant name |
| email | String | Merchant email |
| phone | String | Merchant phone number |
| active | boolean | Merchant account status |

**Responsibilities:**
- Maintain merchant information.
- Identify active and inactive merchants.
- Allow payment processing only for active merchants.

### 3.3 PaymentRequest

Represents the customer's intention to make a payment.

| Attribute | Data Type | Description |
|---|---|---|
| userId | String | Customer ID |
| merchantId | String | Merchant ID |
| amount | BigDecimal | Payment amount |
| paymentType | PaymentType | Selected payment method |
| idempotencyKey | String | Unique key for the logical payment |

**Responsibilities:**
- Carry payment information.
- Provide input to PaymentService.
- Remain immutable after creation.

### 3.4 PaymentTransaction

Represents the actual payment processing lifecycle.

| Attribute | Data Type | Description |
|---|---|---|
| transactionId | UUID | Unique transaction ID |
| userId | String | Customer ID |
| merchantId | String | Merchant ID |
| amount | BigDecimal | Payment amount |
| paymentType | PaymentType | Payment method |
| status | PaymentStatus | Current payment status |
| attemptCount | int | Number of attempts |
| createdAt | LocalDateTime | Transaction creation time |
| updatedAt | LocalDateTime | Last updated time |

**Responsibilities:**
- Maintain transaction details.
- Track payment status.
- Track retry attempts.
- Maintain creation and update timestamps.

### 3.5 PaymentObserver

An interface representing components interested in payment status changes.

| Method | Description |
|---|---|
| onPaymentStatusChanged() | Receives the updated payment transaction. |

Concrete implementations:
- CustomerNotifier
- MerchantNotifier

### 3.6 PaymentProcessor

Represents the common contract for different payment processors.

| Method | Description |
|---|---|
| processPayment() | Executes payment processing. |

Concrete implementations:
- UPIPayment
- CreditCardPayment
- PayPalPayment

---

## 4. Enums

### PaymentType

```java
public enum PaymentType {
    UPI,
    CREDIT_CARD,
    PAYPAL
}
```

### PaymentStatus

```java
public enum PaymentStatus {
    PENDING,
    PROCESSING,
    SUCCESS,
    FAILED
}
```

---

## 5. Class Relationships

| Class | Relationship | Related Class |
|---|---|---|
| PaymentService | Uses | PaymentFactory |
| PaymentService | Uses | MerchantRepository |
| PaymentService | Uses | PaymentNotifier |
| PaymentFactory | Creates | Payment implementations |
| UPIPayment | Implements | Payment |
| CreditCardPayment | Implements | Payment |
| PayPalPayment | Implements | Payment |
| CustomerNotifier | Implements | PaymentObserver |
| MerchantNotifier | Implements | PaymentObserver |
| PaymentNotifier | Maintains | List of PaymentObserver |
| MerchantRepository | Stores | Merchant |

---

## 6. Design Patterns

### 6.1 Strategy Pattern

Used for different payment-processing algorithms.

```text
             Payment
                |
       -------------------
       |        |        |
      UPI      Card     PayPal
```

**Why?**

Each payment method has its own processing implementation. We can add new payment methods without putting all processing logic into one class.

### 6.2 Factory Pattern

Used to select the appropriate payment processor.

```text
PaymentService
      |
      v
PaymentFactory
      |
      v
Payment Processor
```

**Why?**

Centralizes object creation and keeps processor-selection logic out of PaymentService.

### 6.3 Observer Pattern

Used for customer and merchant notifications.

```text
             PaymentNotifier
                    |
           -------------------
           |                 |
     CustomerNotifier  MerchantNotifier
```

**Why?**

PaymentService does not need to know how notifications are delivered. It only notifies registered observers.

### 6.4 Repository Pattern

Used for merchant storage and retrieval.

**Why?**

Separates data-access responsibilities from payment business logic.

---

## 7. Class Responsibilities

| Class | Responsibility |
|---|---|
| User | Customer information |
| Merchant | Merchant information |
| PaymentRequest | Payment input |
| PaymentTransaction | Transaction lifecycle |
| Payment | Payment processor interface |
| UPIPayment | UPI processing |
| CreditCardPayment | Card processing |
| PayPalPayment | PayPal processing |
| PaymentFactory | Select payment processor |
| PaymentObserver | Notification contract |
| CustomerNotifier | Customer notification |
| MerchantNotifier | Merchant notification |
| PaymentNotifier | Observer registration and notification |
| MerchantRepository | Merchant storage |
| PaymentService | Orchestrate payment workflow |
| Main | Application entry point |

---

## 8. Expected APIs

### PaymentService

```java
PaymentTransaction makePayment(PaymentRequest request);
```

### MerchantRepository

```java
void save(Merchant merchant);

Merchant findById(String merchantId);
```

### PaymentFactory

```java
Payment getPayment(PaymentType paymentType);
```

### PaymentNotifier

```java
void addObserver(PaymentObserver observer);

void notifyObservers(PaymentTransaction transaction);
```

### PaymentTransaction

```java
void incrementAttemptCount();

void updateStatus(PaymentStatus status);
```

---

## 9. Payment Workflow

```text
Customer
   |
   v
PaymentRequest
   |
   v
PaymentService
   |
   v
Validate Merchant
   |
   v
Create PaymentTransaction
   |
   v
Set Status = PENDING
   |
   v
PaymentFactory
   |
   v
Select Payment Processor
   |
   v
Set Status = PROCESSING
   |
   v
Process Payment
   |
   +------ Attempt 1
   |
   +------ Attempt 2 (if required)
   |
   +------ Attempt 3 (if required)
   |
   v
Update Final Status
   |
   +------ SUCCESS
   |
   +------ FAILED
   |
   v
PaymentNotifier
   |
   +------ CustomerNotifier
   |
   +------ MerchantNotifier
   |
   v
Return PaymentTransaction
```

---

## 10. Payment Transaction State Lifecycle

```text
       PENDING
          |
          v
      PROCESSING
          |
      -----------
      |         |
      v         v
   SUCCESS    FAILED
```

A failed individual attempt does not immediately transition the transaction to FAILED. The system continues retrying while attempts remain.

---

## 11. Project Structure

```text
payment-gateway/
└── src/main/java/
    ├── enums/
    │   ├── PaymentType.java
    │   └── PaymentStatus.java
    │
    ├── model/
    │   ├── Merchant.java
    │   ├── PaymentRequest.java
    │   └── PaymentTransaction.java
    │
    ├── strategy/
    │   ├── Payment.java
    │   ├── UPIPayment.java
    │   ├── CreditCardPayment.java
    │   └── PayPalPayment.java
    │
    ├── factory/
    │   └── PaymentFactory.java
    │
    ├── observer/
    │   ├── PaymentObserver.java
    │   ├── CustomerNotifier.java
    │   ├── MerchantNotifier.java
    │   └── PaymentNotifier.java
    │
    ├── repository/
    │   └── MerchantRepository.java
    │
    ├── service/
    │   └── PaymentService.java
    │
    └── Main.java
```

---

## 12. Test Scenarios

| Scenario | Expected Result |
|---|---|
| Valid merchant and successful first attempt | SUCCESS |
| First attempt fails, second succeeds | SUCCESS |
| All three attempts fail | FAILED |
| Invalid merchant | Reject payment |
| Inactive merchant | Reject payment |
| UPI payment | UPI processor selected |
| Credit Card payment | Credit Card processor selected |
| PayPal payment | PayPal processor selected |
| Final payment status changes | Notify customer and merchant |
| Zero or negative amount | Reject payment |

---

## 13. Implementation Roadmap

- [ ] Step 1: Create enums.
- [ ] Step 2: Implement Merchant entity.
- [ ] Step 3: Implement MerchantRepository.
- [ ] Step 4: Implement PaymentRequest.
- [ ] Step 5: Implement PaymentTransaction.
- [ ] Step 6: Create Payment strategy interface.
- [ ] Step 7: Implement UPI, Credit Card, and PayPal processors.
- [ ] Step 8: Implement PaymentFactory.
- [ ] Step 9: Implement Observer pattern.
- [ ] Step 10: Implement PaymentService.
- [ ] Step 11: Add retry mechanism.
- [ ] Step 12: Validate merchant before processing.
- [ ] Step 13: Integrate everything in Main.
- [ ] Step 14: Test success and failure scenarios.

---

## 14. Future Enhancements

1. Implement idempotency to prevent duplicate payment processing.
2. Add PaymentRepository to store transactions.
3. Add thread safety for concurrent payment requests.
4. Distinguish transient and permanent processor failures.
5. Add payment timeout and circuit-breaker handling.
6. Implement refunds and cancellations.
7. Add transaction history.
8. Introduce asynchronous notifications.
9. Add audit logging and reconciliation.

---

## 15. Interview Questions

1. Why do we separate PaymentRequest and PaymentTransaction?
2. Why use BigDecimal for monetary values?
3. Explain Strategy vs Factory patterns.
4. Why is Observer suitable for notifications?
5. What happens when all payment attempts fail?
6. How would you prevent duplicate charges?
7. How would you handle a processor timeout after a successful charge?
8. How would you make payment processing thread-safe?
9. How would you implement idempotency?
10. How would you make this system production-ready?

---

**Project Goal:** Build a modular Payment Gateway using Core Java 17 and understand how Strategy, Factory, Observer, and Repository patterns work together in a real-world backend design.