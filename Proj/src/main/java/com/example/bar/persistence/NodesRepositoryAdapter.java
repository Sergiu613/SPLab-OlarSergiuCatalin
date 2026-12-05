package com.example.bar.persistence;

import com.example.bar.model.BarComponent;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class NodesRepositoryAdapter implements CrudRepository<BarComponent, Long> {

    private final NodesJpaRepository jpaRepository;

    public NodesRepositoryAdapter(NodesJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public BarComponent save(BarComponent entity) {
        return jpaRepository.save(entity);
    }

    @Override
    public Optional<BarComponent> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<BarComponent> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
