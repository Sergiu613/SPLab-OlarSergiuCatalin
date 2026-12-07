package com.example.bar.controllers;

import com.example.bar.factory.NodeRequest;
import com.example.bar.model.Bar;
import com.example.bar.observer.BarEvent;
import com.example.bar.observer.BarEventsSubject;
import com.example.bar.persistence.CrudRepository;
import com.example.bar.service.BarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bars")
public class BarsController {

    private final CrudRepository<Bar, Long> barsRepository;
    private final BarService barService;
    private final BarEventsSubject eventsSubject;

    public BarsController(CrudRepository<Bar, Long> barsRepository,
                          BarService barService,
                          BarEventsSubject eventsSubject) {
        this.barsRepository = barsRepository;
        this.barService = barService;
        this.eventsSubject = eventsSubject;
    }

    @GetMapping
    public List<Bar> getAllBars() {
        return barsRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bar> getBarById(@PathVariable Long id) {
        return barsRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Bar> createBar(@RequestBody NodeRequest request) {
        Bar bar = barService.createBar(request);
        eventsSubject.notifyObservers(BarEvent.added(bar, bar.getId()));
        return new ResponseEntity<>(bar, HttpStatus.CREATED);
    }
}
