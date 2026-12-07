package com.example.bar.observer;

public record BarEvent(String action, String type, Long id) {

    public static BarEvent added(Object node, Long id) {
        return new BarEvent("added", node.getClass().getSimpleName(), id);
    }

    public static BarEvent deleted(Object node, Long id) {
        return new BarEvent("deleted", node.getClass().getSimpleName(), id);
    }
}
