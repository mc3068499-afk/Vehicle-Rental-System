package com.vehiclerental.vehiclerental.repository;

import com.vehiclerental.vehiclerental.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}