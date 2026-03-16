package com.my.app.Entity.PaymentStrategies;

import com.my.app.Entity.Interfaces.PaymentStrategy;

public class DebitCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Debit Card Payment: " + amount);
    }
}
