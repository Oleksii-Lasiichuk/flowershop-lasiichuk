package com.example.flowershop.domain;

public class Flower implements Item {
    private double price;
    private double sepalLength;
    private String color;
    private String description;

    public Flower(double price, double sepalLength, String color, String description) {
        this.price = price;
        this.sepalLength = sepalLength;
        this.color = color;
        this.description = description;
    }

    @Override
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getSepalLength() {
        return sepalLength;
    }

    public void setSepalLength(double sepalLength) {
        this.sepalLength = sepalLength;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}