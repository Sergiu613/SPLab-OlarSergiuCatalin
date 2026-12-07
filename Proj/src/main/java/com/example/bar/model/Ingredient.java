package com.example.bar.model;

import com.example.bar.visitor.BarVisitor;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Ingredient extends BarComponent {

    private String name;
    private double volumeMl;
    private double alcoholPercent;
    private double costPerLiter;

    public Ingredient(String name, double volumeMl, double alcoholPercent, double costPerLiter) {
        this.name = name;
        this.volumeMl = volumeMl;
        this.alcoholPercent = alcoholPercent;
        this.costPerLiter = costPerLiter;
    }

    @Override
    public void accept(BarVisitor visitor) {
        visitor.visitIngredient(this);
    }
}
