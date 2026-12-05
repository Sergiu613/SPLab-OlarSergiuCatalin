package com.example.bar.persistence;

import com.example.bar.model.BarComponent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NodesJpaRepository extends JpaRepository<BarComponent, Long> {
}
