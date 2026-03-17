package com.my.app.Model;

import com.my.app.Model.Orders.Meal;
import lombok.Data;

import java.util.List;

@Data
public class Restaurant {
    private int restaurantId;
    private String restaurantName;
    private List<Meal> mealList;
}
