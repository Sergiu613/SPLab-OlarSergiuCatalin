package com.example.bar.visitor;

import com.example.bar.model.Cocktail;
import lombok.Getter;

@Getter
public class CocktailMetrics {

    private final Cocktail cocktail;
    private double volumeMl = 0;
    private double pureAlcoholMl = 0;
    private double cost = 0;
    private int prepTimeSeconds = 0;

    public CocktailMetrics(Cocktail cocktail) {
        this.cocktail = cocktail;
    }

    void addIngredient(double volumeMl, double alcoholPercent, double costPerLiter) {
        this.volumeMl += volumeMl;
        this.pureAlcoholMl += volumeMl * alcoholPercent / 100;
        this.cost += volumeMl * costPerLiter / 1000;
    }

    void addStep(int durationSeconds) {
        this.prepTimeSeconds += durationSeconds;
    }

    public double getAlcoholPercent() {
        return volumeMl == 0 ? 0 : pureAlcoholMl / volumeMl * 100;
    }
}
