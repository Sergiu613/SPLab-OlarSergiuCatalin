package com.example.bar.pricing;

import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class PricingStrategies {

    private final Map<String, PricingStrategy> strategies = new LinkedHashMap<>();

    public PricingStrategies(List<PricingStrategy> available) {
        for (PricingStrategy strategy : available) {
            strategies.put(strategy.getKey(), strategy);
        }
    }

    public PricingStrategy get(String key) {
        PricingStrategy strategy = strategies.get(key);
        if (strategy == null) {
            throw new IllegalArgumentException("Strategie de pret necunoscuta: " + key + ". Disponibile: " + strategies.keySet());
        }
        return strategy;
    }

    public List<PricingStrategy> all() {
        return List.copyOf(strategies.values());
    }
}
