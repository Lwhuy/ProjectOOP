package com.shoppingcart.projectoop;

public class StripesPaymentService implements PaymentService {
    @Override
    public void processPayment(double amount) {
        System.out.println("Stripes Payment");
        System.out.println("Amount: " + amount);

    }
}
