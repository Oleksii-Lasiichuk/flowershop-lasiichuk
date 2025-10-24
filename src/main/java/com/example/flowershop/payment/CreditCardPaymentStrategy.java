package com.example.flowershop.payment;

public class CreditCardPaymentStrategy implements Payment {
    @Override
    public String pay(double price) {
        String message = "Paid " + price + " with Credit Card.";
        System.out.println(message);
        return message;
    }
}