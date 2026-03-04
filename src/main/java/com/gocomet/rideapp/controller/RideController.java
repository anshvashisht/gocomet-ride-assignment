package com.gocomet.rideapp.controller;

import com.gocomet.rideapp.dto.CreateRideRequest;
import com.gocomet.rideapp.entity.Ride;
import com.gocomet.rideapp.service.RideService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rides")
@RequiredArgsConstructor
public class RideController {

    private final RideService rideService;

    @GetMapping
    public List<Ride> getAllRides() {
        return rideService.getAllRides(); // You need to implement this in RideService
    }

    @PostMapping
    public Ride createRide(@RequestBody @Valid CreateRideRequest request) {
        return rideService.createRide(request);
    }
}