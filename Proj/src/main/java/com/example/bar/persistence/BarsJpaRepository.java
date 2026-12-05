package com.example.bar.persistence;

import com.example.bar.model.Bar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BarsJpaRepository extends JpaRepository<Bar, Long> {
}
