package com.example.bar.model;

public class InvalidChildException extends RuntimeException {

    public InvalidChildException(CompositeComponent parent, BarComponent child) {
        super(child.getClass().getSimpleName() + " nu poate fi adaugat in " + parent.getClass().getSimpleName());
    }
}
