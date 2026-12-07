package com.example.bar.visitor;

import com.example.bar.model.*;

import java.util.ArrayList;
import java.util.List;

public class CocktailMetricsVisitor implements BarVisitor {

    private final List<CocktailMetrics> results = new ArrayList<>();
    private CocktailMetrics current;

    public List<CocktailMetrics> getResults() {
        return results;
    }

    @Override
    public void visitBar(Bar bar) {
    }

    @Override
    public void visitMenu(Menu menu) {
    }

    @Override
    public void visitCocktail(Cocktail cocktail) {
        current = new CocktailMetrics(cocktail);
        results.add(current);
    }

    @Override
    public void visitIngredient(Ingredient ingredient) {
        if (current != null) {
            current.addIngredient(ingredient.getVolumeMl(), ingredient.getAlcoholPercent(), ingredient.getCostPerLiter());
        }
    }

    @Override
    public void visitStep(PreparationStep step) {
        if (current != null) {
            current.addStep(step.getDurationSeconds());
        }
    }

    @Override
    public void visitImage(CocktailImage image) {
    }
}
