package com.example.bar.pricing;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class StandardPricing implements PricingStrategy {

    @Override
    public String getKey() {
        return "standard";
    }

    @Override
    public String getDescription() {
        return "Pretul din meniu";
    }

    @Override
    public double price(double listPrice, double cost) {
        return listPrice;
    }
}
