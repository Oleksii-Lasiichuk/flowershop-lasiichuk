package com.example.flowershop.delivery;

import com.example.flowershop.domain.Flower;
import com.example.flowershop.domain.Item;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DeliveryStrategyTest {

    private final List<Item> items = List.of(
            new Flower(10, 1, "red", "red"),
            new Flower(12, 2, "blue", "blue")
    );

    @Test
    void testDhlDelivery() {
        Delivery delivery = new DHLDeliveryStrategy();
        String result = delivery.deliver(items);
        assertEquals("Delivering 2 items by DHL.", result);
    }

    @Test
    void testPostDelivery() {
        Delivery delivery = new PostDeliveryStrategy();
        String result = delivery.deliver(items);
        assertEquals("Delivering 2 items by Post.", result);
    }
}