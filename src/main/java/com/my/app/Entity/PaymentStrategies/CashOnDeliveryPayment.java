package com.my.app.Entity.PaymentStrategies;

import com.my.app.Entity.Interfaces.PaymentStrategy;

public class CashOnDeliveryPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Cash On Delivery Payment: " + amount);
    }
}
