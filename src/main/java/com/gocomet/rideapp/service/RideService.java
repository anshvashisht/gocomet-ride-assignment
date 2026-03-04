package com.gocomet.rideapp.service;

import com.gocomet.rideapp.dto.CreateRideRequest;
import com.gocomet.rideapp.entity.*;
import com.gocomet.rideapp.repository.DriverRepository;
import com.gocomet.rideapp.repository.RideRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RideService {

    private final RideRepository rideRepository;
    private final DriverRepository driverRepository;

    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }

    public Ride createRide(CreateRideRequest request){
        int retries = 3;
        while (retries > 0){
            try {
                return attemptRideCreation(request);
            } catch (ObjectOptimisticLockingFailureException ex) {
                retries--;
                if (retries == 0){
                    throw new RuntimeException("Ride creation failed due to concurrent driver assignment");
                }
            }
        }
        throw new RuntimeException("Unexpected error");
    }

    @Transactional
    public Ride attemptRideCreation(CreateRideRequest request) {

        Driver driver = driverRepository
                .findFirstByStatusOrderByIdAsc(DriverStatus.AVAILABLE)
                .orElseThrow(() -> new RuntimeException("No drivers available"));

        driver.setStatus(DriverStatus.ON_RIDE);

        Ride ride = Ride.builder()
                .pickupLocation(request.getPickupLocation())
                .dropLocation(request.getDropLocation())
                .status(RideStatus.ASSIGNED)
                .driver(driver)
                .build();

        return rideRepository.save(ride);
    }
}