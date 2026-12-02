package service;

import entity.Payment;
import entity.Ticket;
import manager.IDGenerator;
import repository.PaymentRepository;

public class PaymentService {

    private PaymentRepository paymentRepository;
    private PricingService pricingService;

    public PaymentService(PaymentRepository paymentRepository,
                          PricingService pricingService) {
        this.paymentRepository = paymentRepository;
        this.pricingService = pricingService;
    }

    public Payment makePayment(Ticket ticket) {

        double amount = pricingService.calculateParkingFee(ticket);

        String paymentId = IDGenerator.generatePaymentId();

        Payment payment = new Payment(
                paymentId,
                ticket.getTicketId(),
                amount
        );

        paymentRepository.addPayment(payment);

        System.out.println("----------------------------");
        System.out.println("Payment Successful");
        System.out.println("Payment ID : " + payment.getPaymentId());
        System.out.println("Amount     : ₹" + payment.getAmount());
        System.out.println("----------------------------");

        return payment;
    }

    public void displayAllPayments() {

        if (paymentRepository.getTotalPayments() == 0) {
            System.out.println("No Payments Found.");
            return;
        }

        for (Payment payment : paymentRepository.getAllPayments()) {
            System.out.println(payment);
        }
    }
}
