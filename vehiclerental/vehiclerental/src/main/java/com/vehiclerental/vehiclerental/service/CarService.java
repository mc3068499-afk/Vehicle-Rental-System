package com.vehiclerental.vehiclerental.service;

import com.vehiclerental.vehiclerental.models.Car;
import com.vehiclerental.vehiclerental.repository.CarRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CarService {

    private final CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    public Car getCarById(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found with id: " + id));
    }

    public Car createCar(Car car) {
        // New cars start as available by default if not specified
        if (car.getStatus() == null) {
            car.setStatus("AVAILABLE");
        }
        return carRepository.save(car);
    }

    public Car updateCar(Long id, Car updatedCar) {
        Car existing = getCarById(id);
        existing.setBrand(updatedCar.getBrand());
        existing.setModel(updatedCar.getModel());
        existing.setPlateNumber(updatedCar.getPlateNumber());
        existing.setPricePerDay(updatedCar.getPricePerDay());
        existing.setStatus(updatedCar.getStatus());
        return carRepository.save(existing);
    }

    public void deleteCar(Long id) {
        Car existing = getCarById(id);
        carRepository.delete(existing);
    }
}