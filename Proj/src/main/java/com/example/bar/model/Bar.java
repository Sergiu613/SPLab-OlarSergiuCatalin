package com.example.bar.model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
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
}
