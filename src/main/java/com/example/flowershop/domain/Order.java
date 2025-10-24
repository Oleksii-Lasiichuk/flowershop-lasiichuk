package com.example.flowershop.domain;

import com.example.flowershop.delivery.Delivery;
import com.example.flowershop.payment.Payment;

import java.util.LinkedList;
import java.util.List;

public class Order {
    private final List<Item> items = new LinkedList<>();
    private Payment paymentStrategy;
    private Delivery deliveryStrategy;

    public double calculateTotalPrice() {
        return items.stream().mapToDouble(Item::getPrice).sum();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public List<Item> getItems() {
        return items;
    }

    public Payment getPaymentStrategy() {
        return paymentStrategy;
    }

    public void setPaymentStrategy(Payment paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public Delivery getDeliveryStrategy() {
        return deliveryStrategy;
    }

    public void setDeliveryStrategy(Delivery deliveryStrategy) {
        this.deliveryStrategy = deliveryStrategy;
    }
}