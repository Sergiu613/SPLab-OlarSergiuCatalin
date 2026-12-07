package com.example.bar.controllers;

import com.example.bar.pricing.PricingStrategies;
import com.example.bar.pricing.PricingStrategy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pricing")
public class PricingController {

    private final PricingStrategies pricingStrategies;

    public PricingController(PricingStrategies pricingStrategies) {
        this.pricingStrategies = pricingStrategies;
    }

    @GetMapping
    public List<PricingStrategy> getStrategies() {
        return pricingStrategies.all();
    }
}
