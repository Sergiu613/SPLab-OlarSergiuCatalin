package com.example.bar.model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class PreparationStep extends BarComponent {

    private String description;
    private int durationSeconds;

    public PreparationStep(String description, int durationSeconds) {
        this.description = description;
        this.durationSeconds = durationSeconds;
    }
}
