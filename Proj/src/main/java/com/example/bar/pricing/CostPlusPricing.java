package com.example.bar.pricing;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(3)
public class CostPlusPricing implements PricingStrategy {

    private static final double MULTIPLIER = 4;

    @Override
    public String getKey() {
        return "cost-plus";
    }

    @Override
    public String getDescription() {
        return "Pret calculat din cost: de 4 ori costul ingredientelor";
    }

    @Override
    public double price(double listPrice, double cost) {
        return cost * MULTIPLIER;
    }
}
