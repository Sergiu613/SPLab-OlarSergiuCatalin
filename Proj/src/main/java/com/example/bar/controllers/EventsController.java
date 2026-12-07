package com.example.bar.controllers;

import com.example.bar.observer.BarEventsSubject;
import com.example.bar.observer.SseObserver;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;

@RestController
@RequestMapping("/api/events")
public class EventsController {

    private final BarEventsSubject subject;

    public EventsController(BarEventsSubject subject) {
        this.subject = subject;
    }

    @GetMapping
    public SseEmitter subscribe() {
        SseEmitter emitter = new SseEmitter(0L);
        SseObserver observer = new SseObserver(emitter, subject);
        subject.attach(observer);
        emitter.onCompletion(() -> subject.detach(observer));
        emitter.onTimeout(() -> subject.detach(observer));
        emitter.onError(e -> subject.detach(observer));
        try {
            emitter.send(SseEmitter.event().name("connected").data("ok"));
        } catch (IOException e) {
            subject.detach(observer);
        }
        return emitter;
    }
}
