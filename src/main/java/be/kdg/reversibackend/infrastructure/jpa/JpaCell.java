package be.kdg.reversibackend.infrastructure.jpa;

import be.kdg.reversibackend.domain.Disc;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
@Table(name = "cells")
public class JpaCell {
    private int row;
    private int column;
    @Enumerated(EnumType.STRING)
    private Disc disc;
}
