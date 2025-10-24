package com.example.flowershop.delivery;

import com.example.flowershop.domain.Item;

import java.util.List;

public class DHLDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        String message = "Delivering " + items.size() + " items by DHL.";
        System.out.println(message);
        return message;
    }
}