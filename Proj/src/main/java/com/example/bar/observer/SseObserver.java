package com.example.bar.observer;

import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;

public class SseObserver implements Observer {

    private final SseEmitter emitter;
    private final BarEventsSubject subject;

    public SseObserver(SseEmitter emitter, BarEventsSubject subject) {
        this.emitter = emitter;
        this.subject = subject;
    }

    @Override
    public void update(BarEvent event) {
        try {
            emitter.send(SseEmitter.event().name("bar-changed").data(event));
        } catch (IOException | IllegalStateException e) {
            subject.detach(this);
        }
    }
}
