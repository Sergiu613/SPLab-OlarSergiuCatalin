package com.example.bar.model;

import com.example.bar.visitor.BarVisitor;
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

    @Override
    public void accept(BarVisitor visitor) {
        visitor.visitStep(this);
    }
}
