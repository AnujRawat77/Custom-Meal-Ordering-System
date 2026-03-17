package com.my.app.Model.Orders;

import com.my.app.Model.Interfaces.PaymentStrategy;
import lombok.Data;

import java.util.List;

@Data
public class Order {
    private int orderId;
    private List<Meal> meals;
    private String address;
    private double amount;
    private PaymentStrategy paymentStrategy;

    public Order(String address, PaymentStrategy paymentStrategy){
        this.address = address;
        this.paymentStrategy = paymentStrategy;
    }
}
