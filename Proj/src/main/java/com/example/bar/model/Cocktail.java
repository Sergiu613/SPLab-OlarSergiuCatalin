package com.example.bar.model;

import com.example.bar.visitor.BarVisitor;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@JsonPropertyOrder({"id", "name", "sellingPrice", "children"})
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

    @Override
    public void accept(BarVisitor visitor) {
        visitor.visitCocktail(this);
        acceptChildren(visitor);
    }
}
