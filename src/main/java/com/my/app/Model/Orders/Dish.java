package com.my.app.Model.Orders;

import lombok.Data;

@Data
public class Dish {
    private int dishId;
    private int restaurantId;
    private String dishName;
    private int preparationTime;
    private double price;

    private String category;
    private boolean isBestSeller;

    private boolean isVeg;
}
