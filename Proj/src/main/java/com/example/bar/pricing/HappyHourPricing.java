package com.example.bar.pricing;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class HappyHourPricing implements PricingStrategy {

    private static final double DISCOUNT = 0.30;

    @Override
    public String getKey() {
        return "happy-hour";
    }

    @Override
    public String getDescription() {
        return "Pretul din meniu cu 30% reducere";
    }

    @Override
    public double price(double listPrice, double cost) {
        return listPrice * (1 - DISCOUNT);
    }
}
