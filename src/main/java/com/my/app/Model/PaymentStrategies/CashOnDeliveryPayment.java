package com.my.app.Model.PaymentStrategies;

import com.my.app.Model.Interfaces.PaymentStrategy;

public class CashOnDeliveryPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Cash On Delivery Payment: " + amount);
    }
}
