package com.example.bar.model;

import com.example.bar.visitor.BarVisitor;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@JsonPropertyOrder({"id", "name", "children"})
@Getter
@Setter
@NoArgsConstructor
public class Menu extends CompositeComponent {

    private String name;

    public Menu(String name) {
        this.name = name;
    }

    @Override
    public boolean canAccept(BarComponent child) {
        return child instanceof Cocktail;
    }

    @Override
    public void accept(BarVisitor visitor) {
        visitor.visitMenu(this);
        acceptChildren(visitor);
    }
}
