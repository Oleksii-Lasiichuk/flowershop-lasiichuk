package com.example.flowershop.delivery;

import com.example.flowershop.domain.Item;

import java.util.List;

public interface Delivery {
    String deliver(List<Item> items);
}