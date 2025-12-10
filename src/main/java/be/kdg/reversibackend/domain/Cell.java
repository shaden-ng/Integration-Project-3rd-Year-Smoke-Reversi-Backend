package be.kdg.reversibackend.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
@Getter
@AllArgsConstructor
public class Cell {
    private int row;
    private int column;
    private Disc disc;
}
