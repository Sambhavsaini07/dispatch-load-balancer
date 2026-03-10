package com.example.dispatch_load_balancer.model;

import lombok.*;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DispatchPlan {

    private String vehicleId;
    private double totalLoad;
    private double totalDistance;
    private List<Order> assignedOrders;
}