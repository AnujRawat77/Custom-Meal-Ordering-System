package com.my.app.Entity.Orders;

import com.my.app.Entity.Interfaces.PaymentStrategy;

import java.util.List;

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

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public List<Meal> getMeals() {
        return meals;
    }

    public void setMeals(List<Meal> meals) {
        this.meals = meals;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public PaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
}
