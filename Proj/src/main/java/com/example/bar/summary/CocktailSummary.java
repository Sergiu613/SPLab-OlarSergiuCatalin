package com.example.bar.summary;

public record CocktailSummary(
        Long id,
        String name,
        double volumeMl,
        double alcoholPercent,
        double cost,
        double listPrice,
        double price,
        double profit,
        double marginPercent,
        int prepTimeSeconds
) {
}
