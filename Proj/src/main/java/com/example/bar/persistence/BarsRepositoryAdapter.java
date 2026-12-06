package com.example.bar.persistence;

import com.example.bar.model.Bar;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class BarsRepositoryAdapter implements CrudRepository<Bar, Long> {

    private final BarsJpaRepository jpaRepository;

    public BarsRepositoryAdapter(BarsJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Bar save(Bar entity) {
        return jpaRepository.save(entity);
    }

    @Override
    public Optional<Bar> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Bar> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
