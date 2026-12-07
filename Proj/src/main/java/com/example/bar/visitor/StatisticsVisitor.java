package com.example.bar.visitor;

import com.example.bar.model.*;
import lombok.Getter;

@Getter
public class StatisticsVisitor implements BarVisitor {

    private int menus = 0;
    private int cocktails = 0;
    private int ingredients = 0;
    private int steps = 0;
    private int images = 0;

    @Override
    public void visitBar(Bar bar) {
    }

    @Override
    public void visitMenu(Menu menu) {
        menus++;
    }

    @Override
    public void visitCocktail(Cocktail cocktail) {
        cocktails++;
    }

    @Override
    public void visitIngredient(Ingredient ingredient) {
        ingredients++;
    }

    @Override
    public void visitStep(PreparationStep step) {
        steps++;
    }

    @Override
    public void visitImage(CocktailImage image) {
        images++;
    }
}
