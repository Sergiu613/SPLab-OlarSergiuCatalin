package com.example.bar.factory;

import com.example.bar.model.*;
import org.springframework.stereotype.Component;

@Component
public class BarComponentFactory {

    public BarComponent create(NodeRequest request) {
        if (request.type() == null) {
            throw new IllegalArgumentException("Campul type este obligatoriu");
        }
        return switch (request.type()) {
            case "bar" -> new Bar(required(request.name(), "name"), request.address());
            case "menu" -> new Menu(required(request.name(), "name"));
            case "cocktail" -> createCocktail(request);
            case "ingredient" -> new Ingredient(
                    required(request.name(), "name"),
                    positive(request.volumeMl(), "volumeMl"),
                    percent(request.alcoholPercent()),
                    positiveOrZero(request.costPerLiter(), "costPerLiter"));
            case "step" -> new PreparationStep(
                    required(request.description(), "description"),
                    positiveInt(request.durationSeconds(), "durationSeconds"));
            case "image" -> new CocktailImage(required(request.url(), "url"));
            default -> throw new IllegalArgumentException("Tip necunoscut: " + request.type());
        };
    }

    private Cocktail createCocktail(NodeRequest request) {
        Cocktail cocktail = new Cocktail(required(request.name(), "name"));
        cocktail.setSellingPrice(positive(request.sellingPrice(), "sellingPrice"));
        return cocktail;
    }

    private String required(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Campul " + field + " este obligatoriu");
        }
        return value.trim();
    }

    private double positive(Double value, String field) {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("Campul " + field + " trebuie sa fie mai mare ca 0");
        }
        return value;
    }

    private int positiveInt(Integer value, String field) {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("Campul " + field + " trebuie sa fie mai mare ca 0");
        }
        return value;
    }

    private double positiveOrZero(Double value, String field) {
        if (value == null || value < 0) {
            throw new IllegalArgumentException("Campul " + field + " trebuie sa fie cel putin 0");
        }
        return value;
    }

    private double percent(Double value) {
        if (value == null || value < 0 || value > 100) {
            throw new IllegalArgumentException("Campul alcoholPercent trebuie sa fie intre 0 si 100");
        }
        return value;
    }
}
