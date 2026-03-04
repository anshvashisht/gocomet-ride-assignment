package com.gocomet.rideapp.dto;

import com.gocomet.rideapp.entity.DriverStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DriverResponse {

    private Long id;
    private String name;
    private String phoneNumber;
    private DriverStatus status;
}