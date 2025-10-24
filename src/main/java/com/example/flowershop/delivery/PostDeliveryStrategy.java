package com.example.flowershop.delivery;

import com.example.flowershop.domain.Item;

import java.util.List;

public class PostDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        String message = "Delivering " + items.size() + " items by Post.";
        System.out.println(message);
        return message;
    }
}