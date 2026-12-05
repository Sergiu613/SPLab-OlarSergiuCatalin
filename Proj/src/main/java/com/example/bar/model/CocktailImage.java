package com.example.bar.model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class CocktailImage extends BarComponent {

    private String url;

    public CocktailImage(String url) {
        this.url = url;
    }
}
