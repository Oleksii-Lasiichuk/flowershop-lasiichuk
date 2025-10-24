package com.example.flowershop.payment;

public class PayPalPaymentStrategy implements Payment {
    @Override
    public String pay(double price) {
        String message = "Paid " + price + " using PayPal.";
        System.out.println(message);
        return message;
    }
}