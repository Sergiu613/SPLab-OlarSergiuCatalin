package com.example.bar.service;

import com.example.bar.factory.BarComponentFactory;
import com.example.bar.factory.NodeRequest;
import com.example.bar.model.Bar;
import com.example.bar.model.BarComponent;
import com.example.bar.model.CompositeComponent;
import com.example.bar.persistence.CrudRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BarService {

    private final CrudRepository<Bar, Long> barsRepository;
    private final CrudRepository<BarComponent, Long> nodesRepository;
    private final BarComponentFactory factory;

    public BarService(CrudRepository<Bar, Long> barsRepository,
                      CrudRepository<BarComponent, Long> nodesRepository,
                      BarComponentFactory factory) {
        this.barsRepository = barsRepository;
        this.nodesRepository = nodesRepository;
        this.factory = factory;
    }

    @Transactional
    public Bar createBar(NodeRequest request) {
        BarComponent created = factory.create(request);
        if (!(created instanceof Bar bar)) {
            throw new IllegalArgumentException("La /api/bars se poate crea doar un nod de tip bar");
        }
        return barsRepository.save(bar);
    }

    @Transactional
    public BarComponent addChild(Long parentId, NodeRequest request) {
        BarComponent parent = nodesRepository.findById(parentId)
                .orElseThrow(() -> new NodeNotFoundException(parentId));
        if (!(parent instanceof CompositeComponent composite)) {
            throw new IllegalArgumentException(parent.getClass().getSimpleName() + " nu poate avea copii");
        }
        BarComponent child = factory.create(request);
        composite.add(child);
        return nodesRepository.save(child);
    }

    @Transactional
    public BarComponent deleteNode(Long id) {
        BarComponent node = nodesRepository.findById(id)
                .orElseThrow(() -> new NodeNotFoundException(id));
        CompositeComponent parent = node.getParent();
        if (parent != null) {
            parent.remove(node);
        } else {
            nodesRepository.deleteById(id);
        }
        return node;
    }
}
