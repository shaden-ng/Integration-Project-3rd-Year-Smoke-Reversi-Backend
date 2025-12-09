package be.kdg.reversibackend.domain;

import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
public class Cell {
    private int row;
    private int column;
    private Disc disc;
}
