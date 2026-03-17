package com.my.app.Model.PaymentStrategies;

import com.my.app.Model.Interfaces.PaymentStrategy;

public class CreditCardPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("Credit Card Payment: " + amount);
    }
}

