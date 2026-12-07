package com.example.bar.controllers;

import com.example.bar.factory.NodeRequest;
import com.example.bar.model.BarComponent;
import com.example.bar.observer.BarEvent;
import com.example.bar.observer.BarEventsSubject;
import com.example.bar.persistence.CrudRepository;
import com.example.bar.service.BarService;
import com.example.bar.summary.NodeSummary;
import com.example.bar.summary.SummaryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/nodes")
public class NodesController {

    private final CrudRepository<BarComponent, Long> nodesRepository;
    private final BarService barService;
    private final SummaryService summaryService;
    private final BarEventsSubject eventsSubject;

    public NodesController(CrudRepository<BarComponent, Long> nodesRepository,
                           BarService barService,
                           SummaryService summaryService,
                           BarEventsSubject eventsSubject) {
        this.nodesRepository = nodesRepository;
        this.barService = barService;
        this.summaryService = summaryService;
        this.eventsSubject = eventsSubject;
    }

    @GetMapping("/{id}")
    public ResponseEntity<BarComponent> getNodeById(@PathVariable Long id) {
        return nodesRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/summary")
    public NodeSummary getSummary(@PathVariable Long id,
                                  @RequestParam(defaultValue = "standard") String pricing) {
        return summaryService.summarize(id, pricing);
    }

    @PostMapping("/{parentId}/children")
    public ResponseEntity<BarComponent> addChild(@PathVariable Long parentId, @RequestBody NodeRequest request) {
        BarComponent child = barService.addChild(parentId, request);
        eventsSubject.notifyObservers(BarEvent.added(child, child.getId()));
        return new ResponseEntity<>(child, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNode(@PathVariable Long id) {
        BarComponent deleted = barService.deleteNode(id);
        eventsSubject.notifyObservers(BarEvent.deleted(deleted, id));
        return ResponseEntity.noContent().build();
    }
}
