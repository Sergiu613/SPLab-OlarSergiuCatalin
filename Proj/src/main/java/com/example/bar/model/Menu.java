package com.example.bar.model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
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
}
