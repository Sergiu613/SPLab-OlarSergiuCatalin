package com.example.bar.summary;

import java.util.List;

public record NodeSummary(
        Long id,
        String type,
        String name,
        String pricing,
        Counts counts,
        Totals totals,
        List<CocktailSummary> cocktails
) {

    public record Counts(int menus, int cocktails, int ingredients, int steps, int images) {
    }

    public record Totals(
            double cost,
            double revenue,
            double profit,
            double averageMarginPercent,
            double averageAlcoholPercent,
            int prepTimeSeconds
    ) {
    }
}
