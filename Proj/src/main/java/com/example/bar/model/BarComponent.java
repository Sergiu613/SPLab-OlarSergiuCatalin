package com.example.bar.model;

import com.example.bar.visitor.BarVisitor;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Bar.class, name = "bar"),
        @JsonSubTypes.Type(value = Menu.class, name = "menu"),
        @JsonSubTypes.Type(value = Cocktail.class, name = "cocktail"),
        @JsonSubTypes.Type(value = Ingredient.class, name = "ingredient"),
        @JsonSubTypes.Type(value = PreparationStep.class, name = "step"),
        @JsonSubTypes.Type(value = CocktailImage.class, name = "image")
})
@JsonPropertyOrder({"id", "name"})
@Getter
@Setter
@NoArgsConstructor
public abstract class BarComponent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "parent_id")
    private CompositeComponent parent;

    public abstract void accept(BarVisitor visitor);
}
