package be.kdg.reversibackend.domain;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.ValueObject;

@Embeddable
@Getter
@AllArgsConstructor
public class Cell {
    private int row;
    private int column;
    private Disc disc;

    public Cell() {} // Jpa constructor
}
