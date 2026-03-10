package com.example.dispatch_load_balancer.service;

import com.example.dispatch_load_balancer.model.*;
import com.example.dispatch_load_balancer.util.*;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DispatchServiceImpl implements DispatchService {

    private final List<Order> orders = new ArrayList<>();
    private final List<Vehicle> vehicles = new ArrayList<>();

    @Override
    public void addOrders(List<Order> orderList){
        orders.addAll(orderList);
    }

    @Override
    public void addVehicles(List<Vehicle> vehicleList){
        vehicles.addAll(vehicleList);
    }

    @Override
    public List<DispatchPlan> generateDispatchPlan(){

        orders.sort(new PriorityComparator());

        Map<String,DispatchPlan> planMap = new HashMap<>();

        for(Vehicle v:vehicles){

            planMap.put(
                    v.getVehicleId(),
                    new DispatchPlan(
                            v.getVehicleId(),
                            0,
                            0,
                            new ArrayList<>()
                    )
            );
        }

        for(Order order:orders){

            Vehicle bestVehicle=null;
            double minDistance=Double.MAX_VALUE;

            for(Vehicle vehicle:vehicles){

                if(vehicle.getCurrentLoad()+order.getPackageWeight()
                        > vehicle.getCapacity())
                    continue;

                double distance=
                        HaversineUtil.calculateDistance(
                                vehicle.getCurrentLatitude(),
                                vehicle.getCurrentLongitude(),
                                order.getLatitude(),
                                order.getLongitude()
                        );

                if(distance<minDistance){

                    minDistance=distance;
                    bestVehicle=vehicle;
                }
            }

            if(bestVehicle!=null){

                bestVehicle.setCurrentLoad(
                        bestVehicle.getCurrentLoad()
                                +order.getPackageWeight()
                );

                DispatchPlan plan=
                        planMap.get(bestVehicle.getVehicleId());

                plan.getAssignedOrders().add(order);

                plan.setTotalLoad(bestVehicle.getCurrentLoad());

                plan.setTotalDistance(
                        plan.getTotalDistance()+minDistance
                );
            }
        }

        return new ArrayList<>(planMap.values());
    }
}