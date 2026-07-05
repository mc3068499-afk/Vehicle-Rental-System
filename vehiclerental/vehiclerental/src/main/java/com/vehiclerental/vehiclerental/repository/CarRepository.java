package com.vehiclerental.vehiclerental.repository;

import com.vehiclerental.vehiclerental.models.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<Car, Long> {
}