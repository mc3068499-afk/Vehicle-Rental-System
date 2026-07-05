package com.vehiclerental.vehiclerental.repository;

import com.vehiclerental.vehiclerental.models.Rental;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RentalRepository extends JpaRepository<Rental, Long> {
}