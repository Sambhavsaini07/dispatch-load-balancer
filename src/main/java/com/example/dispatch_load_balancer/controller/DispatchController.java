package com.example.dispatch_load_balancer.controller;

import com.example.dispatch_load_balancer.dto.*;
import com.example.dispatch_load_balancer.service.DispatchService;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dispatch")
public class DispatchController {

    private final DispatchService dispatchService;

    public DispatchController(DispatchService dispatchService){
        this.dispatchService = dispatchService;
    }

    @PostMapping("/orders")
    public Map<String,String> addOrders(
            @RequestBody OrderRequest request){

        dispatchService.addOrders(request.getOrders());

        return Map.of(
                "message","Delivery orders accepted",
                "status","success"
        );
    }

    @PostMapping("/vehicles")
    public Map<String,String> addVehicles(
            @RequestBody VehicleRequest request){

        dispatchService.addVehicles(request.getVehicles());

        return Map.of(
                "message","Vehicle details accepted",
                "status","success"
        );
    }

    @GetMapping("/plan")
    public Object getPlan(){

        return dispatchService.generateDispatchPlan();
    }
}