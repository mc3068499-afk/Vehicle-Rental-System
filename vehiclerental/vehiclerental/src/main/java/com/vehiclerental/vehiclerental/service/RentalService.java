package com.vehiclerental.vehiclerental.service;

import com.vehiclerental.vehiclerental.models.Car;
import com.vehiclerental.vehiclerental.models.Customer;
import com.vehiclerental.vehiclerental.models.Rental;
import com.vehiclerental.vehiclerental.repository.CarRepository;
import com.vehiclerental.vehiclerental.repository.CustomerRepository;
import com.vehiclerental.vehiclerental.repository.RentalRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final CustomerRepository customerRepository;
    private final CarRepository carRepository;

    public RentalService(RentalRepository rentalRepository,
                         CustomerRepository customerRepository,
                         CarRepository carRepository) {
        this.rentalRepository = rentalRepository;
        this.customerRepository = customerRepository;
        this.carRepository = carRepository;
    }

    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }

    public Rental getRentalById(Long id) {
        return rentalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rental not found with id: " + id));
    }

    public Rental createRental(Long customerId, Long carId, LocalDate rentalDate) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + customerId));

        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found with id: " + carId));

        // Business rule: can't rent a car that's already rented or in maintenance
        if (!"AVAILABLE".equals(car.getStatus())) {
            throw new RuntimeException("Car is not available for rental");
        }

        Rental rental = new Rental();
        rental.setCustomer(customer);
        rental.setCar(car);
        rental.setRentalDate(rentalDate);
        rental.setStatus("ACTIVE");

        // Mark the car as rented so no one else can book it
        car.setStatus("RENTED");
        carRepository.save(car);

        return rentalRepository.save(rental);
    }

    public Rental returnCar(Long rentalId, LocalDate returnDate) {
        Rental rental = getRentalById(rentalId);
        Car car = rental.getCar();

        // Calculate total cost: number of days rented x price per day
        long days = ChronoUnit.DAYS.between(rental.getRentalDate(), returnDate);
        if (days < 1) {
            days = 1; // charge at least 1 day even for same-day returns
        }
        double totalCost = days * car.getPricePerDay();

        rental.setReturnDate(returnDate);
        rental.setTotalCost(totalCost);
        rental.setStatus("COMPLETED");

        // Free up the car for future rentals
        car.setStatus("AVAILABLE");
        carRepository.save(car);

        return rentalRepository.save(rental);
    }

    public void deleteRental(Long id) {
        Rental rental = getRentalById(id);

        // If deleting an active rental, free the car first
        if ("ACTIVE".equals(rental.getStatus())) {
            Car car = rental.getCar();
            car.setStatus("AVAILABLE");
            carRepository.save(car);
        }

        rentalRepository.delete(rental);
    }
}