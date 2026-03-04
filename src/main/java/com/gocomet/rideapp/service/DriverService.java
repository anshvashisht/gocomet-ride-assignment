package com.gocomet.rideapp.service;

import com.gocomet.rideapp.dto.DriverResponse;
import com.gocomet.rideapp.entity.Driver;
import com.gocomet.rideapp.entity.DriverStatus;
import com.gocomet.rideapp.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DriverService {

    private final DriverRepository driverRepository;

    public DriverResponse createDriver(String name, String phoneNumber) {
        Driver driver = Driver.builder()
                .name(name)
                .phoneNumber(phoneNumber)
                .status(DriverStatus.OFFLINE)
                .build();

        Driver saved = driverRepository.save(driver);

        return mapToResponse(saved);
    }

    private DriverResponse mapToResponse(Driver driver) {
        return DriverResponse.builder()
                .id(driver.getId())
                .name(driver.getName())
                .phoneNumber(driver.getPhoneNumber())
                .status(driver.getStatus())
                .build();
    }

    @Transactional
    public Driver assignDriver() {
        Driver driver = driverRepository.findFirstByStatusOrderByIdAsc(DriverStatus.AVAILABLE).orElseThrow(() -> new RuntimeException("No drivers available"));
        driver.setStatus(DriverStatus.ON_RIDE);

        return driver;
    }

    public List<Driver> getAvailableDrivers() {
        return driverRepository.findByStatus(DriverStatus.AVAILABLE);
    }

    @Transactional
    public Driver updateDriverStatus(Long driverId, DriverStatus status) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        driver.setStatus(status);
        return driver;
    }
}