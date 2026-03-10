package com.example.dispatch_load_balancer.service;

import com.example.dispatch_load_balancer.model.*;
import java.util.List;

public interface DispatchService {

    void addOrders(List<Order> orders);

    void addVehicles(List<Vehicle> vehicles);

    Object generateDispatchPlan();
}