package com.example.bar.model;

import com.example.bar.visitor.BarVisitor;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor
public abstract class CompositeComponent extends BarComponent {

    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @OrderBy("id")
    private List<BarComponent> children = new ArrayList<>();

    public void add(BarComponent child) {
        if (!canAccept(child)) {
            throw new InvalidChildException(this, child);
        }
        children.add(child);
        child.setParent(this);
    }

    public void remove(BarComponent child) {
        children.remove(child);
        child.setParent(null);
    }

    public abstract boolean canAccept(BarComponent child);

    protected void acceptChildren(BarVisitor visitor) {
        for (BarComponent child : children) {
            child.accept(visitor);
        }
    }
}
