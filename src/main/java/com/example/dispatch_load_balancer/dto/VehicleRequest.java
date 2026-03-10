package com.example.dispatch_load_balancer.dto;

import com.example.dispatch_load_balancer.model.Vehicle;
import lombok.Data;
import java.util.List;

@Data
public class VehicleRequest {

    private List<Vehicle> vehicles;
}