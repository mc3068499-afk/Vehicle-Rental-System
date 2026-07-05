package com.vehiclerental.vehiclerental.repository;

import com.vehiclerental.vehiclerental.models.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}