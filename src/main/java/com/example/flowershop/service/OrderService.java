package com.example.flowershop.service;

import com.example.flowershop.delivery.DHLDeliveryStrategy;
import com.example.flowershop.delivery.PostDeliveryStrategy;
import com.example.flowershop.domain.Order;
import com.example.flowershop.payment.CreditCardPaymentStrategy;
import com.example.flowershop.payment.PayPalPaymentStrategy;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public String processOrder(Order order, String paymentType, String deliveryType) {
        // Set payment strategy based on parameter
        if ("paypal".equalsIgnoreCase(paymentType)) {
            order.setPaymentStrategy(new PayPalPaymentStrategy());
        } else {
            order.setPaymentStrategy(new CreditCardPaymentStrategy());
        }

        // Set delivery strategy based on parameter
        if ("dhl".equalsIgnoreCase(deliveryType)) {
            order.setDeliveryStrategy(new DHLDeliveryStrategy());
        } else {
            order.setDeliveryStrategy(new PostDeliveryStrategy());
        }

        double price = order.calculateTotalPrice();
        String paymentStatus = order.getPaymentStrategy().pay(price);
        String deliveryStatus = order.getDeliveryStrategy().deliver(order.getItems());

        return "Order processed! " + paymentStatus + " " + deliveryStatus;
    }
}