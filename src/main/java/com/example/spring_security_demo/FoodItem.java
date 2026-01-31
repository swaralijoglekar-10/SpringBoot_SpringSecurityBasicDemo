package com.example.spring_security_demo;

import lombok.AllArgsConstructor;
import lombok.Data;

//@Data
//@AllArgsConstructor
public class FoodItem {
    private long id;
    private String name;
    private int calories;
    private double proteinGrams;

    public FoodItem(long id, String name, int calories, double proteinGrams) {
        this.id = id;
        this.name = name;
        this.calories = calories;
        this.proteinGrams = proteinGrams;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCalories() {
        return calories;
    }

    public double getProteinGrams() {
        return proteinGrams;
    }
}
