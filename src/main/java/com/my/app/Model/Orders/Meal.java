package com.my.app.Model.Orders;

import lombok.Data;

import java.util.List;

@Data
public class Meal {
    private int mealId;
    private List<Dish> dishes;
    private double amount;
}
