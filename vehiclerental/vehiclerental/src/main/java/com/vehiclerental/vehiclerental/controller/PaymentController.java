package com.vehiclerental.vehiclerental.controller;

import com.vehiclerental.vehiclerental.models.Payment;
import com.vehiclerental.vehiclerental.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping
    public ResponseEntity<List<Payment>> getAllPayments() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }

    // POST /api/payments?rentalId=1&amount=75.00&paymentMethod=CASH
    @PostMapping
    public ResponseEntity<Payment> createPayment(@RequestParam Long rentalId,
                                                 @RequestParam Double amount,
                                                 @RequestParam String paymentMethod) {
        Payment payment = paymentService.createPayment(rentalId, amount, paymentMethod);
        return ResponseEntity.status(HttpStatus.CREATED).body(payment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        paymentService.deletePayment(id);
        return ResponseEntity.noContent().build();
    }
}