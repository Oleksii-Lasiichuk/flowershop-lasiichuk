package com.example.flowershop.controller;

import com.example.flowershop.domain.Flower;
import com.example.flowershop.domain.Order;
import com.example.flowershop.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/process")
    public String processOrder(
            @RequestParam(defaultValue = "paypal") String payment,
            @RequestParam(defaultValue = "dhl") String delivery) {

        // Create a sample order
        Order order = new Order();
        order.addItem(new Flower(25.5, 5.1, "red", "A beautiful red rose."));
        order.addItem(new Flower(15.0, 3.4, "white", "A lovely white tulip."));

        return orderService.processOrder(order, payment, delivery);
    }
}