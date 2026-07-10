package com.cognizant.strategy;

public class StrategyTest {

    public static void main(String[] args) {

        PaymentContext context = new PaymentContext();

        // Pay using Credit Card
        context.setPaymentStrategy(new CreditCardPayment());
        context.executePayment(5000);

        // Pay using PayPal
        context.setPaymentStrategy(new PayPalPayment());
        context.executePayment(2500);
    }
}
