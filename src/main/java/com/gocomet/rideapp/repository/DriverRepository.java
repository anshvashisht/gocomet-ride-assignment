package com.gocomet.rideapp.repository;

import com.gocomet.rideapp.entity.Driver;
import com.gocomet.rideapp.entity.DriverStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DriverRepository extends JpaRepository<Driver, Long> {

    List<Driver> findByStatus(DriverStatus status);

    Optional<Driver> findFirstByStatusOrderByIdAsc(DriverStatus status);
}