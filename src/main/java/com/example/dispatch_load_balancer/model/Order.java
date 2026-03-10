package com.example.dispatch_load_balancer.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    private String orderId;
    private double latitude;
    private double longitude;
    private String address;
    private double packageWeight;
    private String priority;
}