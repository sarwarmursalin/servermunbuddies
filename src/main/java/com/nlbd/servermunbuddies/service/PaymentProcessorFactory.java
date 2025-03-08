package com.nlbd.servermunbuddies.service;

public class PaymentProcessorFactory {
    public static PaymentProcessor getPaymentProcessor(String paymentMethod) {
        return switch (paymentMethod) {
            case "DebitCard" -> new DebitCardPaymentProcessor();
            case "CreditCard" -> new CreditCardPaymentProcessor();
            default -> new CashPaymentProcessor();
        };
    }
}
