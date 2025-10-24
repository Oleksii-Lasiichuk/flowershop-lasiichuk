package com.example.flowershop.payment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PaymentStrategyTest {

    @Test
    void testCreditCardPayment() {
        Payment payment = new CreditCardPaymentStrategy();
        String result = payment.pay(100.0);
        assertEquals("Paid 100.0 with Credit Card.", result);
    }

    @Test
    void testPayPalPayment() {
        Payment payment = new PayPalPaymentStrategy();
        String result = payment.pay(75.5);
        assertEquals("Paid 75.5 using PayPal.", result);
    }
}