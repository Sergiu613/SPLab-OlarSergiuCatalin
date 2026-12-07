package com.example.bar.model;

import com.example.bar.visitor.BarVisitor;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@JsonPropertyOrder({"id", "name", "address", "children"})
@Getter
@Setter
@NoArgsConstructor
public class Bar extends CompositeComponent {

    private String name;
    private String address;

    public Bar(String name, String address) {
        this.name = name;
        this.address = address;
    }

    @Override
    public boolean canAccept(BarComponent child) {
        return child instanceof Menu;
    }

    @Override
    public void accept(BarVisitor visitor) {
        visitor.visitBar(this);
        acceptChildren(visitor);
    }
}
