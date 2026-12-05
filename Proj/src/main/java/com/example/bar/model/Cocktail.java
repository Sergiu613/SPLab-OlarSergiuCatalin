package com.example.bar.model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Cocktail extends CompositeComponent {

    private String name;
    private double sellingPrice;

    public Cocktail(String name) {
        this.name = name;
    }

    @Override
    public boolean canAccept(BarComponent child) {
        if (child instanceof CocktailImage) {
            return getChildren().stream().noneMatch(CocktailImage.class::isInstance);
        }
        return child instanceof Ingredient || child instanceof PreparationStep;
    }
}
