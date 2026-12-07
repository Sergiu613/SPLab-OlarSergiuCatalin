package com.example.bar.visitor;

import com.example.bar.model.*;

public interface BarVisitor {

    void visitBar(Bar bar);

    void visitMenu(Menu menu);

    void visitCocktail(Cocktail cocktail);

    void visitIngredient(Ingredient ingredient);

    void visitStep(PreparationStep step);

    void visitImage(CocktailImage image);
}
