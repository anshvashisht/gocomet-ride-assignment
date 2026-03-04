package com.gocomet.rideapp.controller;

import com.gocomet.rideapp.dto.CreateDriverRequest;
import com.gocomet.rideapp.dto.DriverResponse;
import com.gocomet.rideapp.entity.Driver;
import com.gocomet.rideapp.entity.DriverStatus;
import com.gocomet.rideapp.service.DriverService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drivers")
@RequiredArgsConstructor
public class DriverController {

    private final DriverService driverService;

    @PostMapping
    public DriverResponse createDriver(@RequestBody @jakarta.validation.Valid CreateDriverRequest request) {
        String name = request.getName();
        String phone = request.getPhoneNumber();
        return driverService.createDriver(name, phone);
    }

    @GetMapping("/available")
    public List<Driver> getAvailableDrivers() {
        return driverService.getAvailableDrivers();
    }

    @PatchMapping("/{id}/status")
    public Driver updateStatus(@PathVariable Long id,
                             @RequestParam DriverStatus status) {
        return driverService.updateDriverStatus(id, status);
    }
}