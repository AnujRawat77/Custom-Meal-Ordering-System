package com.my.app.Model.PaymentStrategies;

import com.my.app.Model.Interfaces.PaymentStrategy;

public class DebitCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Debit Card Payment: " + amount);
    }
}
