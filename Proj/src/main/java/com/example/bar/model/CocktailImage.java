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
public class CocktailImage extends BarComponent {

    private String url;

    public CocktailImage(String url) {
        this.url = url;
    }

    @Override
    public void accept(BarVisitor visitor) {
        visitor.visitImage(this);
    }
}
