package repository;

import entity.Payment;

import java.util.Collection;
import java.util.HashMap;

public class PaymentRepository {

    private HashMap<String, Payment> payments;

    public PaymentRepository() {
        payments = new HashMap<>();
    }

    public boolean addPayment(Payment payment) {

        if (payments.containsKey(payment.getPaymentId())) {
            return false;
        }

        payments.put(payment.getPaymentId(), payment);
        return true;
    }

    public Payment getPayment(String paymentId) {
        return payments.get(paymentId);
    }

    public boolean removePayment(String paymentId) {

        if (!payments.containsKey(paymentId)) {
            return false;
        }

        payments.remove(paymentId);
        return true;
    }

    public boolean containsPayment(String paymentId) {
        return payments.containsKey(paymentId);
    }

    public Collection<Payment> getAllPayments() {
        return payments.values();
    }

    public int getTotalPayments() {
        return payments.size();
    }
}
