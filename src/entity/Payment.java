package entity;

import enums.PaymentStatus;

import java.time.LocalDateTime;

public class Payment {

    private String paymentId;
    private String ticketId;
    private double amount;
    private LocalDateTime paymentTime;
    private PaymentStatus paymentStatus;

    public Payment(String paymentId, String ticketId, double amount) {
        this.paymentId = paymentId;
        this.ticketId = ticketId;
        this.amount = amount;
        this.paymentTime = LocalDateTime.now();
        this.paymentStatus = PaymentStatus.PAID;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public String getTicketId() {
        return ticketId;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getPaymentTime() {
        return paymentTime;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentId='" + paymentId + '\'' +
                ", ticketId='" + ticketId + '\'' +
                ", amount=" + amount +
                ", paymentTime=" + paymentTime +
                ", paymentStatus=" + paymentStatus +
                '}';
    }
}
