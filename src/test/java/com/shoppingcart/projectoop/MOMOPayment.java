package com.shoppingcart.projectoop;

import org.springframework.stereotype.Service;

@Service
public class MOMOPayment implements PaymentService {
    @Override
    public void processPayment(double amount){
        System.out.println("MOMO Payment");
        System.out.println("Amount: " + amount);

    }
}
