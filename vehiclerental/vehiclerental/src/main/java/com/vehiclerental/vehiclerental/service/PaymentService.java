package com.vehiclerental.vehiclerental.service;

import com.vehiclerental.vehiclerental.models.Payment;
import com.vehiclerental.vehiclerental.models.Rental;
import com.vehiclerental.vehiclerental.repository.PaymentRepository;
import com.vehiclerental.vehiclerental.repository.RentalRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final RentalRepository rentalRepository;

    public PaymentService(PaymentRepository paymentRepository, RentalRepository rentalRepository) {
        this.paymentRepository = paymentRepository;
        this.rentalRepository = rentalRepository;
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
    }

    public Payment createPayment(Long rentalId, Double amount, String paymentMethod) {
        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new RuntimeException("Rental not found with id: " + rentalId));

        Payment payment = new Payment();
        payment.setRental(rental);
        payment.setAmount(amount);
        payment.setPaymentDate(LocalDate.now());
        payment.setPaymentMethod(paymentMethod);

        return paymentRepository.save(payment);
    }

    public void deletePayment(Long id) {
        Payment existing = getPaymentById(id);
        paymentRepository.delete(existing);
    }
}