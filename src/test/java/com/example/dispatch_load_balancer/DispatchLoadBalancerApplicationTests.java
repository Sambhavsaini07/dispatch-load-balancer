package com.example.dispatch_load_balancer;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.dispatch_load_balancer.model.Order;
import com.example.dispatch_load_balancer.model.Vehicle;
import com.example.dispatch_load_balancer.model.DispatchPlan;
import com.example.dispatch_load_balancer.service.DispatchService;

@SpringBootTest
class DispatchLoadBalancerApplicationTests {

    @Autowired
    DispatchService dispatchService;

    @Test
    void testPriorityAssignment(){

        Order o1 = new Order("1",28,77,"A",10,"HIGH");
        Order o2 = new Order("2",28,77,"B",10,"LOW");

        Vehicle v = new Vehicle("V1",100,28,77,"Delhi",0);

        dispatchService.addOrders(List.of(o1,o2));
        dispatchService.addVehicles(List.of(v));

        Object plan = dispatchService.generateDispatchPlan();

        assertEquals("1",
        ((DispatchPlan) ((List<?>) plan).get(0)).getAssignedOrders().get(0).getOrderId());
    }
}