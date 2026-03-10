package com.example.dispatch_load_balancer.util;

import com.example.dispatch_load_balancer.model.Order;
import java.util.*;

public class PriorityComparator implements Comparator<Order> {

    private static final Map<String,Integer> priorityMap =
            Map.of("HIGH",1,"MEDIUM",2,"LOW",3);

    @Override
    public int compare(Order o1,Order o2){

        return priorityMap.get(o1.getPriority())
                - priorityMap.get(o2.getPriority());
    }
}