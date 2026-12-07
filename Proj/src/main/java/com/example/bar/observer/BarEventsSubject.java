package com.example.bar.observer;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class BarEventsSubject {

    private final List<Observer> observers = new CopyOnWriteArrayList<>();

    public void attach(Observer observer) {
        observers.add(observer);
    }

    public void detach(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers(BarEvent event) {
        for (Observer observer : observers) {
            observer.update(event);
        }
    }
}
