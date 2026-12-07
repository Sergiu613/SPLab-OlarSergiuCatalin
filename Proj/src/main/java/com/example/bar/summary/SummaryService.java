package com.example.bar.summary;

import com.example.bar.model.*;
import com.example.bar.persistence.CrudRepository;
import com.example.bar.pricing.PricingStrategies;
import com.example.bar.pricing.PricingStrategy;
import com.example.bar.service.NodeNotFoundException;
import com.example.bar.visitor.CocktailMetrics;
import com.example.bar.visitor.CocktailMetricsVisitor;
import com.example.bar.visitor.StatisticsVisitor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SummaryService {

    private final CrudRepository<BarComponent, Long> nodesRepository;
    private final PricingStrategies pricingStrategies;

    public SummaryService(CrudRepository<BarComponent, Long> nodesRepository, PricingStrategies pricingStrategies) {
        this.nodesRepository = nodesRepository;
        this.pricingStrategies = pricingStrategies;
    }

    @Transactional(readOnly = true)
    public NodeSummary summarize(Long id, String pricingKey) {
        BarComponent node = nodesRepository.findById(id)
                .orElseThrow(() -> new NodeNotFoundException(id));
        if (!(node instanceof CompositeComponent)) {
            throw new IllegalArgumentException("Summary este disponibil doar pentru bar, meniu sau cocktail");
        }
        PricingStrategy strategy = pricingStrategies.get(pricingKey);

        StatisticsVisitor statistics = new StatisticsVisitor();
        CocktailMetricsVisitor metrics = new CocktailMetricsVisitor();
        node.accept(statistics);
        node.accept(metrics);

        List<CocktailSummary> cocktails = metrics.getResults().stream()
                .map(m -> toCocktailSummary(m, strategy))
                .toList();

        return new NodeSummary(
                node.getId(),
                typeOf(node),
                nameOf(node),
                strategy.getKey(),
                new NodeSummary.Counts(statistics.getMenus(), statistics.getCocktails(),
                        statistics.getIngredients(), statistics.getSteps(), statistics.getImages()),
                totals(cocktails),
                cocktails);
    }

    private CocktailSummary toCocktailSummary(CocktailMetrics m, PricingStrategy strategy) {
        double listPrice = m.getCocktail().getSellingPrice();
        double price = strategy.price(listPrice, m.getCost());
        double profit = price - m.getCost();
        double margin = price == 0 ? 0 : profit / price * 100;
        return new CocktailSummary(
                m.getCocktail().getId(),
                m.getCocktail().getName(),
                round(m.getVolumeMl()),
                round(m.getAlcoholPercent()),
                round(m.getCost()),
                round(listPrice),
                round(price),
                round(profit),
                round(margin),
                m.getPrepTimeSeconds());
    }

    private NodeSummary.Totals totals(List<CocktailSummary> cocktails) {
        double cost = cocktails.stream().mapToDouble(CocktailSummary::cost).sum();
        double revenue = cocktails.stream().mapToDouble(CocktailSummary::price).sum();
        double profit = cocktails.stream().mapToDouble(CocktailSummary::profit).sum();
        double avgMargin = cocktails.stream().mapToDouble(CocktailSummary::marginPercent).average().orElse(0);
        double avgAlcohol = cocktails.stream().mapToDouble(CocktailSummary::alcoholPercent).average().orElse(0);
        int prepTime = cocktails.stream().mapToInt(CocktailSummary::prepTimeSeconds).sum();
        return new NodeSummary.Totals(round(cost), round(revenue), round(profit), round(avgMargin), round(avgAlcohol), prepTime);
    }

    private String typeOf(BarComponent node) {
        if (node instanceof Bar) return "bar";
        if (node instanceof Menu) return "menu";
        return "cocktail";
    }

    private String nameOf(BarComponent node) {
        if (node instanceof Bar bar) return bar.getName();
        if (node instanceof Menu menu) return menu.getName();
        return ((Cocktail) node).getName();
    }

    private double round(double value) {
        return Math.round(value * 100) / 100.0;
    }
}
