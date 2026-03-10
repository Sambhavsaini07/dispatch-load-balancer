package com.example.dispatch_load_balancer.dto;

import com.example.dispatch_load_balancer.model.Order;
import lombok.Data;
import java.util.List;

@Data
public class OrderRequest {

    private List<Order> orders;
}