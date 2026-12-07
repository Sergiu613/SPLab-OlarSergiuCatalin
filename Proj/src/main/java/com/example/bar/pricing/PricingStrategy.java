package com.example.bar.pricing;

public interface PricingStrategy {

    String getKey();

    String getDescription();

    double price(double listPrice, double cost);
}
