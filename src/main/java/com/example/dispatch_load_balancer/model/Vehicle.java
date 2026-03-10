package com.example.dispatch_load_balancer.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Vehicle {

    private String vehicleId;
    private double capacity;
    private double currentLatitude;
    private double currentLongitude;
    private String currentAddress;

    private double currentLoad = 0;
}