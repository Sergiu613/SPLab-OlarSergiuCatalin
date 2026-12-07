package com.example.bar.seed;

import com.example.bar.builder.CocktailBuilder;
import com.example.bar.model.Bar;
import com.example.bar.model.Menu;
import com.example.bar.persistence.CrudRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final CrudRepository<Bar, Long> barsRepository;

    public DataSeeder(CrudRepository<Bar, Long> barsRepository) {
        this.barsRepository = barsRepository;
    }

    @Override
    public void run(String... args) {
        if (!barsRepository.findAll().isEmpty()) {
            return;
        }

        Menu classics = new Menu("Clasice");
        classics.add(CocktailBuilder.cocktail("Mojito")
                .sellingPrice(32)
                .ingredient("Rom alb", 50, 40, 120)
                .ingredient("Sirop de zahar", 20, 0, 20)
                .ingredient("Suc de lime", 30, 0, 40)
                .ingredient("Apa minerala", 100, 0, 5)
                .step("Zdrobeste 8 frunze de menta cu siropul", 30)
                .step("Adauga sucul de lime si romul", 15)
                .step("Umple paharul cu gheata si apa minerala", 20)
                .image("/images/mojito.svg")
                .build());
        classics.add(CocktailBuilder.cocktail("Negroni")
                .sellingPrice(38)
                .ingredient("Gin", 30, 40, 150)
                .ingredient("Campari", 30, 25, 130)
                .ingredient("Vermut rosu", 30, 16, 70)
                .step("Toarna ingredientele peste gheata", 15)
                .step("Amesteca 20 de secunde", 20)
                .step("Decoreaza cu coaja de portocala", 10)
                .image("/images/negroni.svg")
                .build());
        classics.add(CocktailBuilder.cocktail("Margarita")
                .sellingPrice(35)
                .ingredient("Tequila", 50, 40, 160)
                .ingredient("Triple sec", 25, 40, 110)
                .ingredient("Suc de lime", 25, 0, 40)
                .step("Agita ingredientele cu gheata", 20)
                .step("Strecoara in pahar cu margine de sare", 15)
                .image("/images/margarita.svg")
                .build());

        Menu noAlcohol = new Menu("Fara alcool");
        noAlcohol.add(CocktailBuilder.cocktail("Virgin Mojito")
                .sellingPrice(22)
                .ingredient("Sirop de zahar", 20, 0, 20)
                .ingredient("Suc de lime", 30, 0, 40)
                .ingredient("Apa minerala", 150, 0, 5)
                .step("Zdrobeste 8 frunze de menta cu siropul", 30)
                .step("Adauga gheata, lime si apa minerala", 20)
                .image("/images/virgin-mojito.svg")
                .build());

        Bar bar = new Bar("Distilerie", "Str. Lalelelor 12, Timisoara");
        bar.add(classics);
        bar.add(noAlcohol);
        barsRepository.save(bar);
    }
}
