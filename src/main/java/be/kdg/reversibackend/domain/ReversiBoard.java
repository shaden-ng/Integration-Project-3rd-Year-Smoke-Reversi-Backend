package be.kdg.reversibackend.domain;

import org.jmolecules.ddd.annotation.Entity;


@Entity
public class ReversiBoard {
    public static int BOARD_SIZE = 8;
    private Cell[][] cells;
    private int[][] directions;
}
