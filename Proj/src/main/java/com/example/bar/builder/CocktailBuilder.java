package com.example.bar.builder;

import com.example.bar.model.Cocktail;
import com.example.bar.model.CocktailImage;
import com.example.bar.model.Ingredient;
import com.example.bar.model.PreparationStep;

public class CocktailBuilder {

    private final Cocktail cocktail;
    private boolean hasIngredient = false;

    private CocktailBuilder(String name) {
        this.cocktail = new Cocktail(name);
    }

    public static CocktailBuilder cocktail(String name) {
        return new CocktailBuilder(name);
    }

    public CocktailBuilder sellingPrice(double price) {
        cocktail.setSellingPrice(price);
        return this;
    }

    public CocktailBuilder ingredient(String name, double volumeMl, double alcoholPercent, double costPerLiter) {
        cocktail.add(new Ingredient(name, volumeMl, alcoholPercent, costPerLiter));
        hasIngredient = true;
        return this;
    }

    public CocktailBuilder step(String description, int durationSeconds) {
        cocktail.add(new PreparationStep(description, durationSeconds));
        return this;
    }

    public CocktailBuilder image(String url) {
        cocktail.add(new CocktailImage(url));
        return this;
    }

    public Cocktail build() {
        if (!hasIngredient) {
            throw new IllegalStateException("Cocktailul " + cocktail.getName() + " trebuie sa aiba cel putin un ingredient");
        }
        if (cocktail.getSellingPrice() <= 0) {
            throw new IllegalStateException("Cocktailul " + cocktail.getName() + " trebuie sa aiba un pret de vanzare");
        }
        return cocktail;
    }
}
